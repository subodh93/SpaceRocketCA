package com.thesubodhgupta.spacerocketca.data.repository

import com.thesubodhgupta.spacerocketca.data.local.dao.RocketDao
import com.thesubodhgupta.spacerocketca.data.mapper.toDomain
import com.thesubodhgupta.spacerocketca.data.mapper.toEntity
import com.thesubodhgupta.spacerocketca.data.network.NetworkMonitor
import com.thesubodhgupta.spacerocketca.data.remote.api.SpaceXApi
import com.thesubodhgupta.spacerocketca.domain.model.Rocket
import com.thesubodhgupta.spacerocketca.domain.repository.RocketRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class RocketRepositoryImpl(
    private val api: SpaceXApi,
    private val dao: RocketDao,
    private val ioDispatcher: CoroutineDispatcher,
    private val networkMonitor: NetworkMonitor
) : RocketRepository {

    override fun getRockets(): Flow<List<Rocket>> =
        dao.getRockets().map { list -> list.map { it.toDomain() } }

    override suspend fun refreshRockets() = withContext(ioDispatcher) {
        // If there is no internet, don't even try the network call.
        // UI will keep showing whatever is in the local database (if anything),
        // and if DB is also empty the list screen will show an empty state.
        if (!networkMonitor.isConnected()) {
            return@withContext
        }

        try {
            val remote = api.getRockets()
            val entities = remote.map { it.toEntity() }
            dao.clearAll()
            dao.insertAll(entities)
        } catch (_: Exception) {
            // Swallow for now; UI will keep showing cached data
        }
    }

    override fun getRocketById(id: String): Flow<Rocket?> =
        dao.getRocketById(id).map { it?.toDomain() }
}

