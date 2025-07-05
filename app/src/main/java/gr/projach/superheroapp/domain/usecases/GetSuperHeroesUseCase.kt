package gr.projach.superheroapp.domain.usecases

import gr.projach.superheroapp.domain.DataResult
import gr.projach.superheroapp.domain.SuperHeroesRepository
import gr.projach.superheroapp.domain.model.SuperHeroModel
import javax.inject.Inject

class GetSuperHeroesUseCase @Inject constructor(
    private val repository: SuperHeroesRepository
) {
    suspend fun invoke(
        limit: Int,
        offset: Int
    ): DataResult<List<SuperHeroModel>> {
        return repository.fetchMarvelCharacters(
            limit = limit,
            offset = offset
        )
    }
}