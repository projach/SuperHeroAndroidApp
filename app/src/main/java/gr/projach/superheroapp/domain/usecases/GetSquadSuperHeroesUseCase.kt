package gr.projach.superheroapp.domain.usecases

import gr.projach.superheroapp.domain.DataResult
import gr.projach.superheroapp.domain.SuperHeroesRepository
import gr.projach.superheroapp.domain.model.SuperHeroModel
import javax.inject.Inject

class GetSquadSuperHeroesUseCase @Inject constructor(
    private val repository: SuperHeroesRepository
) {
    suspend fun invoke(): DataResult<List<SuperHeroModel>> =
        repository.getSuperHeroesSquad()
}