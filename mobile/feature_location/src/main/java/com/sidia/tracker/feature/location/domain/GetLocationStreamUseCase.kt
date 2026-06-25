package com.sidia.tracker.feature.location.domain

import com.sidia.tracker.core.location.LocationProvider

class GetLocationStreamUseCase(private val locationProvider: LocationProvider) {
    operator fun invoke() = locationProvider.locationUpdates()
}
