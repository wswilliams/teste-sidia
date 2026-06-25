package com.sidia.tracker.feature.location.data

import com.sidia.tracker.core.database.dao.LocationDao
import com.sidia.tracker.core.database.entity.LocationEntity
import com.sidia.tracker.core.location.LocationSnapshot
import com.sidia.tracker.core.utils.Result
import com.sidia.tracker.core.utils.runSafely
import com.sidia.tracker.feature.location.domain.LocationRepository

class LocationRepositoryImpl(
    private val api: LocationApi,
    private val locationDao: LocationDao
) : LocationRepository {
    override suspend fun saveAndSync(location: LocationSnapshot): Result<Unit> = runSafely {
        val localId = locationDao.insert(location.toEntity())
        api.sendLocation(location.toRequest())
        locationDao.markSynced(listOf(localId))
        syncPending()
    }

    override suspend fun syncPending(): Result<Unit> = runSafely {
        val pending = locationDao.getPendingSync()
        val syncedIds = pending.mapNotNull { entity ->
            runCatching {
                api.sendLocation(entity.toRequest())
                entity.id
            }.getOrNull()
        }
        if (syncedIds.isNotEmpty()) {
            locationDao.markSynced(syncedIds)
        }
    }
}

private fun LocationSnapshot.toEntity() = LocationEntity(
    latitude = latitude,
    longitude = longitude,
    accuracyMeters = accuracyMeters,
    timestampMillis = timestampMillis,
    synced = false
)

private fun LocationSnapshot.toRequest() = LocationRequest(
    latitude = latitude,
    longitude = longitude,
    accuracyMeters = accuracyMeters,
    timestampMillis = timestampMillis
)

private fun LocationEntity.toRequest() = LocationRequest(
    latitude = latitude,
    longitude = longitude,
    accuracyMeters = accuracyMeters,
    timestampMillis = timestampMillis
)
