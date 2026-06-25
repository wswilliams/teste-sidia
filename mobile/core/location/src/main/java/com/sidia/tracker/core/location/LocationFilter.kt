package com.sidia.tracker.core.location

class LocationFilter {
    fun accept(location: LocationSnapshot, config: LocationConfig): Boolean {
        return location.accuracyMeters <= config.maxAcceptedAccuracyMeters
    }
}
