package com.plum.superheroapp.di

import android.content.Context
import androidx.room.Room
import com.plum.superheroapp.data.source.local.SuperHeroesSquadDao
import com.plum.superheroapp.data.source.local.SuperHeroesSquadDatabase
import com.plum.superheroapp.domain.DATABASE_NAME
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SuperHeroSquadDatabaseModule{
    @Provides
    @Singleton
    fun provideFavoriteSuperHeroDatabase(@ApplicationContext context: Context) : SuperHeroesSquadDatabase =
        Room.databaseBuilder(
            context,
            SuperHeroesSquadDatabase::class.java,
            DATABASE_NAME
        ).build()

    @Provides
    fun provideFavoriteSuperHeroDao(database: SuperHeroesSquadDatabase): SuperHeroesSquadDao =
        database.dao
}