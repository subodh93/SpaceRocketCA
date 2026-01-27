package com.thesubodhgupta.spacerocketca.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.thesubodhgupta.spacerocketca.data.local.entity.RocketEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RocketDao {

    @Query("SELECT * FROM rockets")
    fun getRockets(): Flow<List<RocketEntity>>

    @Query("SELECT * FROM rockets WHERE id = :id LIMIT 1")
    fun getRocketById(id: String): Flow<RocketEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(rockets: List<RocketEntity>)

    @Query("DELETE FROM rockets")
    suspend fun clearAll()
}

