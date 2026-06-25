package com.sidia.tracker.feature.dashboard.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sidia.tracker.feature.dashboard.components.LocationCard
import com.sidia.tracker.feature.dashboard.components.MapView

@Composable
fun DashboardScreen(
    onOpenLocation: () -> Unit,
    onOpenUsers: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Dashboard", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))
        MapView()
        Spacer(modifier = Modifier.height(16.dp))
        LocationCard(
            title = "Pipeline de localização",
            description = "GPS, filtro, ViewModel, use case, repository, API e Room."
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onOpenLocation, modifier = Modifier.fillMaxWidth()) {
            Text("Rastreamento")
        }
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedButton(onClick = onOpenUsers, modifier = Modifier.fillMaxWidth()) {
            Text("Usuários")
        }
    }
}
