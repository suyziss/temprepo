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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.suyziss.network.R
import com.suyziss.network.domain.model.NetworkSnapshot
import com.suyziss.network.domain.model.NetworkTransport

@Composable
fun DashboardScreen(network: NetworkSnapshot, contentPadding: PaddingValues, onOpenTest: () -> Unit, onOpenNetwork: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(contentPadding).padding(horizontal = 20.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Text(stringResource(R.string.dashboard_title), style = MaterialTheme.typography.headlineMedium)
        Text(stringResource(R.string.dashboard_overview), style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(stringResource(R.string.connection), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                Text(stringResource(if (network.connected) R.string.connected else R.string.disconnected), style = MaterialTheme.typography.headlineSmall)
                Text(transportLabel(network.transport), style = MaterialTheme.typography.bodyLarge)
                Text(
                    stringResource(if (network.validated) R.string.internet_verified else if (network.connected) R.string.internet_unverified else R.string.waiting_network),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            MetricCard(stringResource(R.string.internet), stringResource(if (network.validated) R.string.available else R.string.unknown), Modifier.weight(1f))
            MetricCard(stringResource(R.string.metered), stringResource(if (network.isMetered) R.string.yes else R.string.no), Modifier.weight(1f))
        }
        Spacer(Modifier.height(2.dp))
        Button(onClick = onOpenTest, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.open_speed_test)) }
        OutlinedButton(onClick = onOpenNetwork, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.network_details)) }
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

@Composable
private fun transportLabel(transport: NetworkTransport): String = stringResource(when (transport) {
    NetworkTransport.WIFI -> R.string.wifi
    NetworkTransport.CELLULAR -> R.string.mobile_network
    NetworkTransport.ETHERNET -> R.string.ethernet
    NetworkTransport.VPN -> R.string.vpn
    NetworkTransport.OTHER -> R.string.other_connection
    NetworkTransport.NONE -> R.string.no_active_network
})
