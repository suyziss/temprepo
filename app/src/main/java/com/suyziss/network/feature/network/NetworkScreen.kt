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
import androidx.compose.ui.unit.dp
import com.suyziss.network.domain.model.NetworkSnapshot
import com.suyziss.network.domain.model.NetworkTransport

@Composable
fun NetworkScreen(network: NetworkSnapshot, contentPadding: PaddingValues) {
    Column(Modifier.fillMaxSize().padding(contentPadding).padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Network", style = MaterialTheme.typography.headlineMedium)
        Text("Live system information", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        InfoCard("Transport", transportName(network.transport))
        InfoCard("Connection", if (network.connected) "Available" else "Unavailable")
        InfoCard("Internet validation", if (network.validated) "Validated by Android" else "Not validated")
        InfoCard("Metered connection", if (network.isMetered) "Metered" else "Not metered")
        Text("Wi-Fi radio details, cellular metrics, DNS and diagnostics require separate platform-specific modules and permission handling.",
            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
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

private fun transportName(transport: NetworkTransport) = when (transport) {
    NetworkTransport.WIFI -> "Wi-Fi"
    NetworkTransport.CELLULAR -> "Mobile network"
    NetworkTransport.ETHERNET -> "Ethernet"
    NetworkTransport.VPN -> "VPN"
    NetworkTransport.OTHER -> "Other"
    NetworkTransport.NONE -> "None"
}
