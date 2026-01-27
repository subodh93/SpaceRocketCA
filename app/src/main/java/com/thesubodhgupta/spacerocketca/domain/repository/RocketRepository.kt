package com.thesubodhgupta.spacerocketca.domain.repository

import com.thesubodhgupta.spacerocketca.domain.model.Rocket
import kotlinx.coroutines.flow.Flow

interface RocketRepository {
    fun getRockets(): Flow<List<Rocket>>
    suspend fun refreshRockets()
    fun getRocketById(id: String): Flow<Rocket?>
}

