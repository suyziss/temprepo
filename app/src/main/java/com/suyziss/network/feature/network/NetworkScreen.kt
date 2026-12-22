package com.suyziss.network.feature.network

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.suyziss.network.R
import com.suyziss.network.domain.model.NetworkSnapshot
import com.suyziss.network.domain.model.NetworkTransport

@Composable
fun NetworkScreen(network: NetworkSnapshot, contentPadding: PaddingValues) {
    Column(Modifier.fillMaxSize().padding(contentPadding).padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text(stringResource(R.string.nav_network), style = MaterialTheme.typography.headlineMedium)
        Text(stringResource(R.string.live_system_info), style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
        InfoCard(stringResource(R.string.transport), transportName(network.transport))
        InfoCard(stringResource(R.string.connection), stringResource(if (network.connected) R.string.available else R.string.disconnected))
        InfoCard(stringResource(R.string.internet_validation), stringResource(if (network.validated) R.string.validated_by_android else R.string.not_validated))
        InfoCard(stringResource(R.string.metered_connection), stringResource(if (network.isMetered) R.string.yes else R.string.not_metered))
        Text(stringResource(R.string.network_module_note), style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun InfoCard(label: String, value: String) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(value, style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Composable
private fun transportName(transport: NetworkTransport): String = stringResource(when (transport) {
    NetworkTransport.WIFI -> R.string.wifi
    NetworkTransport.CELLULAR -> R.string.mobile_network
    NetworkTransport.ETHERNET -> R.string.ethernet
    NetworkTransport.VPN -> R.string.vpn
    NetworkTransport.OTHER -> R.string.other_connection
    NetworkTransport.NONE -> R.string.no_active_network
})
