package com.sidia.tracker.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.sidia.tracker.core.database.dao.LocationDao
import com.sidia.tracker.core.database.entity.LocationEntity

@Database(
    entities = [LocationEntity::class],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun locationDao(): LocationDao
}
