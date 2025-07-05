package gr.projach.superheroapp.domain.usecases

import gr.projach.superheroapp.domain.DataResult
import gr.projach.superheroapp.domain.SuperHeroesRepository
import javax.inject.Inject

class GetIsSuperHeroInSquadUseCase @Inject constructor(
    private val repository: SuperHeroesRepository
) {
    suspend fun invoke(id: Int): DataResult<Boolean> =
        repository.getIsSuperHeroInSquad(id)
}