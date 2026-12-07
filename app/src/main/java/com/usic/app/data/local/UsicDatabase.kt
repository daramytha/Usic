package com.usic.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [TrackEntity::class], version = 1, exportSchema = false)
abstract class UsicDatabase : RoomDatabase() {
    abstract fun trackDao(): TrackDao
}
