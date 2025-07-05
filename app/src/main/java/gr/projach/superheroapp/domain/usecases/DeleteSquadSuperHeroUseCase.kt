package gr.projach.superheroapp.domain.usecases

import gr.projach.superheroapp.domain.SuperHeroesRepository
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