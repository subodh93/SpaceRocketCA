package com.thesubodhgupta.spacerocketca.di

import com.thesubodhgupta.spacerocketca.data.local.dao.RocketDao
import com.thesubodhgupta.spacerocketca.data.network.NetworkMonitor
import com.thesubodhgupta.spacerocketca.data.remote.api.SpaceXApi
import com.thesubodhgupta.spacerocketca.data.repository.RocketRepositoryImpl
import com.thesubodhgupta.spacerocketca.domain.repository.RocketRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindRocketRepository(
        impl: RocketRepositoryImpl
    ): RocketRepository

    companion object {
        @Provides
        @Singleton
        fun provideRocketRepositoryImpl(
            api: SpaceXApi,
            dao: RocketDao,
            ioDispatcher: CoroutineDispatcher,
            networkMonitor: NetworkMonitor
        ): RocketRepositoryImpl = RocketRepositoryImpl(api, dao, ioDispatcher, networkMonitor)

        @Provides
        @Singleton
        fun provideIoDispatcher(): CoroutineDispatcher = Dispatchers.IO
    }
}

