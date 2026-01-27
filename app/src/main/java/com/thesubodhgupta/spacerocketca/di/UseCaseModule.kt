package com.thesubodhgupta.spacerocketca.di

import com.thesubodhgupta.spacerocketca.domain.repository.RocketRepository
import com.thesubodhgupta.spacerocketca.domain.usecase.GetRocketDetailUseCase
import com.thesubodhgupta.spacerocketca.domain.usecase.GetRocketsUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideGetRocketsUseCase(repository: RocketRepository): GetRocketsUseCase =
        GetRocketsUseCase(repository)

    @Provides
    @Singleton
    fun provideGetRocketDetailUseCase(repository: RocketRepository): GetRocketDetailUseCase =
        GetRocketDetailUseCase(repository)
}

