package gr.projach.superheroapp.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import gr.projach.superheroapp.data.SuperHeroesRepositoryImpl
import gr.projach.superheroapp.domain.SuperHeroesRepository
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