package gr.projach.superheroapp.domain.usecases

import gr.projach.superheroapp.domain.SuperHeroesRepository
import gr.projach.superheroapp.domain.model.SuperHeroModel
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