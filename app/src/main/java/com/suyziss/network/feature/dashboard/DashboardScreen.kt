package com.suyziss.network.feature.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.suyziss.network.domain.model.NetworkSnapshot
import com.suyziss.network.domain.model.NetworkTransport

@Composable
fun DashboardScreen(network: NetworkSnapshot, contentPadding: PaddingValues, onOpenTest: () -> Unit, onOpenNetwork: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(contentPadding).padding(horizontal = 20.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Text("Suyziss Network", style = MaterialTheme.typography.headlineMedium)
        Text("Network overview", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("CONNECTION", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                Text(if (network.connected) "Connected" else "Disconnected", style = MaterialTheme.typography.headlineSmall)
                Text(transportLabel(network.transport), style = MaterialTheme.typography.bodyLarge)
                Text(
                    if (network.validated) "Internet access verified by Android"
                    else if (network.connected) "Network connected · internet not verified"
                    else "Waiting for a network connection",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            MetricCard("Internet", if (network.validated) "Available" else "Unknown", Modifier.weight(1f))
            MetricCard("Metered", if (network.isMetered) "Yes" else "No", Modifier.weight(1f))
        }
        Spacer(Modifier.height(2.dp))
        Button(onClick = onOpenTest, modifier = Modifier.fillMaxWidth()) { Text("Open Speed Test") }
        OutlinedButton(onClick = onOpenNetwork, modifier = Modifier.fillMaxWidth()) { Text("Network details") }
    }
}

@Composable
private fun MetricCard(title: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier, shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(title, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(value, style = MaterialTheme.typography.titleMedium)
        }
    }
}

private fun transportLabel(transport: NetworkTransport): String = when (transport) {
    NetworkTransport.WIFI -> "Wi-Fi"
    NetworkTransport.CELLULAR -> "Mobile network"
    NetworkTransport.ETHERNET -> "Ethernet"
    NetworkTransport.VPN -> "VPN"
    NetworkTransport.OTHER -> "Other connection"
    NetworkTransport.NONE -> "No active network"
}
