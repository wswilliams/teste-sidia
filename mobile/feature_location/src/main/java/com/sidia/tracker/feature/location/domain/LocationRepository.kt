package com.sidia.tracker.feature.location.domain

import com.sidia.tracker.core.location.LocationSnapshot
import com.sidia.tracker.core.utils.Result

interface LocationRepository {
    suspend fun saveAndSync(location: LocationSnapshot): Result<Unit>
    suspend fun syncPending(): Result<Unit>
}
