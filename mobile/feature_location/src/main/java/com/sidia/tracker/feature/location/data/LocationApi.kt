package com.sidia.tracker.feature.location.data

import retrofit2.http.Body
import retrofit2.http.POST

interface LocationApi {
    @POST("locations")
    suspend fun sendLocation(@Body request: LocationRequest)
}

data class LocationRequest(
    val latitude: Double,
    val longitude: Double,
    val accuracyMeters: Float,
    val timestampMillis: Long
)
