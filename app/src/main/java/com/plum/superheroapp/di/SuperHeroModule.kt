package com.plum.superheroapp.di

import com.plum.superheroapp.data.SuperHeroesRepositoryImpl
import com.plum.superheroapp.domain.SuperHeroesRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class SuperHeroModule {
    @Binds
    @Singleton
    abstract fun bindSuperHeroesRepository(
        impl: SuperHeroesRepositoryImpl
    ): SuperHeroesRepository
}