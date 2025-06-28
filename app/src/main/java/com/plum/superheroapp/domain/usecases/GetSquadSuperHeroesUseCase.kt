package com.plum.superheroapp.domain.usecases

import com.plum.superheroapp.domain.SuperHeroesRepository
import com.plum.superheroapp.domain.model.SuperHeroModel
import javax.inject.Inject

class GetSquadSuperHeroesUseCase @Inject constructor(
    private val repository: SuperHeroesRepository
) {
    suspend fun invoke(): List<SuperHeroModel> =
        repository.getSuperHeroesSquad()
}