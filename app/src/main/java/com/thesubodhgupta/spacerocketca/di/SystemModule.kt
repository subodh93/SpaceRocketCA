package com.thesubodhgupta.spacerocketca.di

import com.thesubodhgupta.spacerocketca.data.network.AndroidNetworkMonitor
import com.thesubodhgupta.spacerocketca.data.network.NetworkMonitor
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class SystemModule {

    @Binds
    @Singleton
    abstract fun bindNetworkMonitor(
        impl: AndroidNetworkMonitor
    ): NetworkMonitor
}

