package com.suyziss.network.data.repository

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import com.suyziss.network.domain.model.NetworkSnapshot
import com.suyziss.network.domain.model.NetworkTransport
import com.suyziss.network.domain.repository.NetworkRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.withContext
import kotlinx.coroutines.Dispatchers

class AndroidNetworkRepository @Inject constructor(
    @ApplicationContext context: Context
) : NetworkRepository {
    private val connectivityManager =
        context.getSystemService(ConnectivityManager::class.java)

    override fun observeNetwork(): Flow<NetworkSnapshot> = callbackFlow {
        fun publish() {
            trySend(readSnapshot())
        }

        val callback = object : ConnectivityManager.NetworkCallback() {
            override fun onAvailable(network: Network) = publish()
            override fun onLost(network: Network) = publish()
            override fun onCapabilitiesChanged(
                network: Network,
                networkCapabilities: NetworkCapabilities
            ) = publish()
        }

        publish()
        val request = NetworkRequest.Builder().build()
        connectivityManager.registerNetworkCallback(request, callback)
        awaitClose { connectivityManager.unregisterNetworkCallback(callback) }
    }.distinctUntilChanged()

    override suspend fun currentNetwork(): NetworkSnapshot =
        withContext(Dispatchers.IO) { readSnapshot() }

    private fun readSnapshot(): NetworkSnapshot {
        val network = connectivityManager.activeNetwork
            ?: return NetworkSnapshot(false, false, NetworkTransport.NONE, false)
        val capabilities = connectivityManager.getNetworkCapabilities(network)
            ?: return NetworkSnapshot(false, false, NetworkTransport.NONE, false)

        val transport = when {
            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> NetworkTransport.WIFI
            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> NetworkTransport.CELLULAR
            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> NetworkTransport.ETHERNET
            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_VPN) -> NetworkTransport.VPN
            else -> NetworkTransport.OTHER
        }

        return NetworkSnapshot(
            connected = true,
            validated = capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED),
            transport = transport,
            isMetered = !capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_NOT_METERED)
        )
    }
}
