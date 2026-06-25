package com.sidia.tracker.core.location

import android.annotation.SuppressLint
import android.location.Location
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.Priority
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.mapNotNull

class AndroidLocationClient(
    private val fusedLocationProviderClient: FusedLocationProviderClient,
    private val config: LocationConfig,
    private val filter: LocationFilter
) : LocationProvider {
    @SuppressLint("MissingPermission")
    override fun locationUpdates(): Flow<LocationSnapshot> {
        val request = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, config.intervalMillis)
            .setMinUpdateDistanceMeters(config.minDistanceMeters)
            .build()

        return callbackFlow {
            val callback = object : LocationCallback() {
                override fun onLocationResult(result: LocationResult) {
                    result.lastLocation?.let { location -> trySend(location.toSnapshot()) }
                }
            }

            fusedLocationProviderClient.requestLocationUpdates(request, callback, null)
            awaitClose { fusedLocationProviderClient.removeLocationUpdates(callback) }
        }.mapNotNull { snapshot ->
            snapshot.takeIf { filter.accept(it, config) }
        }
    }
}

private fun Location.toSnapshot(): LocationSnapshot {
    return LocationSnapshot(
        latitude = latitude,
        longitude = longitude,
        accuracyMeters = accuracy,
        timestampMillis = time
    )
}
