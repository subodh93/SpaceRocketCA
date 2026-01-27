package com.thesubodhgupta.spacerocketca.di

import android.content.Context
import androidx.room.Room
import com.thesubodhgupta.spacerocketca.data.local.RocketDatabase
import com.thesubodhgupta.spacerocketca.data.local.dao.RocketDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): RocketDatabase =
        Room.databaseBuilder(
            context,
            RocketDatabase::class.java,
            "rockets.db"
        ).build()

    @Provides
    @Singleton
    fun provideRocketDao(db: RocketDatabase): RocketDao = db.rocketDao()
}

