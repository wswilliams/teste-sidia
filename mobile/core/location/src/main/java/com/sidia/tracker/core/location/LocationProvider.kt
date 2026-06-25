package com.sidia.tracker.core.location

import kotlinx.coroutines.flow.Flow

interface LocationProvider {
    fun locationUpdates(): Flow<LocationSnapshot>
}
