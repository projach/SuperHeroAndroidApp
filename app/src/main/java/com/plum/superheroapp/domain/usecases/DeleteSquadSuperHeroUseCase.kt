package com.plum.superheroapp.domain.usecases

import com.plum.superheroapp.domain.SuperHeroesRepository
import javax.inject.Inject

class DeleteSquadSuperHeroUseCase @Inject constructor(
    private val repository: SuperHeroesRepository
) {
    suspend fun invoke(
        id: Int
    ) {
        repository.deleteSquadSuperHero(
            id = id
        )
    }
}