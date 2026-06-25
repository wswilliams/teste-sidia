package com.sidia.tracker.feature.location.presentation

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun LocationScreen(viewModel: LocationViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val location = state.currentLocation
    val context = LocalContext.current

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { granted ->
            if (granted) viewModel.startTracking()
        }
    )

    // Auto-start tracking as soon as the screen is displayed (requirement: when authenticated,
    // the app must automatically collect and send geolocation)
    LaunchedEffect(Unit) {
        val permission = Manifest.permission.ACCESS_FINE_LOCATION
        val granted = ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED
        if (granted) {
            viewModel.startTracking()
        } else {
            permissionLauncher.launch(permission)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Localização atual", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Latitude:  ${location?.latitude ?: "-"}", style = MaterialTheme.typography.bodyLarge)
        Text(text = "Longitude: ${location?.longitude ?: "-"}", style = MaterialTheme.typography.bodyLarge)
        Text(text = "Precisão:  ${location?.accuracyMeters ?: "-"} m", style = MaterialTheme.typography.bodyMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Status: ${state.lastSyncStatus}",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.outline
        )
        Spacer(modifier = Modifier.height(16.dp))
        // Fallback button in case permission was denied and the user wants to retry
        if (!state.tracking) {
            Button(
                onClick = {
                    val permission = Manifest.permission.ACCESS_FINE_LOCATION
                    val granted = ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED
                    if (granted) viewModel.startTracking() else permissionLauncher.launch(permission)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Iniciar rastreamento")
            }
        }
        state.error?.let {
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = it, color = MaterialTheme.colorScheme.error)
        }
    }
}
