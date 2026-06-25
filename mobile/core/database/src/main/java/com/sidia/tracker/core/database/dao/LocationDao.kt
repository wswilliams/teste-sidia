package com.sidia.tracker.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.sidia.tracker.core.database.entity.LocationEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LocationDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(location: LocationEntity): Long

    @Query("SELECT * FROM locations ORDER BY timestampMillis DESC")
    fun observeLocations(): Flow<List<LocationEntity>>

    @Query("SELECT * FROM locations WHERE synced = 0 ORDER BY timestampMillis ASC")
    suspend fun getPendingSync(): List<LocationEntity>

    @Query("UPDATE locations SET synced = 1 WHERE id IN (:ids)")
    suspend fun markSynced(ids: List<Long>)
}
