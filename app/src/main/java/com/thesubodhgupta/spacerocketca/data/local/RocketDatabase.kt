package com.thesubodhgupta.spacerocketca.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.thesubodhgupta.spacerocketca.data.local.dao.RocketDao
import com.thesubodhgupta.spacerocketca.data.local.entity.RocketEntity

@Database(
    entities = [RocketEntity::class],
    version = 1,
    exportSchema = false
)
abstract class RocketDatabase : RoomDatabase() {
    abstract fun rocketDao(): RocketDao
}

