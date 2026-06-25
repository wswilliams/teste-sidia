package com.sidia.tracker.feature.location.domain

import com.sidia.tracker.core.location.LocationSnapshot
import com.sidia.tracker.core.utils.Constants
import com.sidia.tracker.core.utils.Result

class SendLocationUseCase(private val repository: LocationRepository) {
    private var lastSentAtMillis = 0L

    suspend operator fun invoke(location: LocationSnapshot): Result<Unit> {
        val now = System.currentTimeMillis()
        if (now - lastSentAtMillis < Constants.LOCATION_RATE_LIMIT_MS) {
            return Result.Success(Unit)
        }

        lastSentAtMillis = now
        return repository.saveAndSync(location)
    }
}
