package com.suyziss.network.feature.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.suyziss.network.domain.model.NetworkSnapshot
import com.suyziss.network.domain.model.NetworkTransport
import com.suyziss.network.domain.repository.NetworkRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class DashboardViewModel @Inject constructor(
    repository: NetworkRepository
) : ViewModel() {
    val network: StateFlow<NetworkSnapshot> = repository.observeNetwork()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = NetworkSnapshot(
                connected = false,
                validated = false,
                transport = NetworkTransport.NONE,
                isMetered = false
            )
        )
}
