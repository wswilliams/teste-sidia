package com.sidia.tracker.core.location

data class LocationConfig(
    val intervalMillis: Long = 5_000L,
    val minDistanceMeters: Float = 8f,
    val maxAcceptedAccuracyMeters: Float = 50f
)
