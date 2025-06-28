package com.plum.superheroapp.domain.usecases

import com.plum.superheroapp.domain.SuperHeroesRepository
import javax.inject.Inject

class GetIsSuperHeroInSquadUseCase @Inject constructor(
    private val repository: SuperHeroesRepository
) {
    suspend fun invoke(id: Int): Boolean =
        repository.getIsSuperHeroInSquad(id)
}