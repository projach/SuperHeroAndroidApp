package com.plum.superheroapp.domain.usecases

import com.plum.superheroapp.domain.SuperHeroesRepository
import com.plum.superheroapp.domain.model.SuperHeroModel
import javax.inject.Inject

class SetSquadSuperHeroUseCase @Inject constructor(
    private val repository: SuperHeroesRepository
) {
    suspend fun invoke(
        superHero: SuperHeroModel
    ) {
         repository.setSquadSuperHero(
             id = superHero.id,
             name = superHero.name,
             description = superHero.description,
             imgUrl = superHero.imgUrl
         )
    }
}