package com.plum.superheroapp.domain.usecases

import com.plum.superheroapp.domain.DataResult
import com.plum.superheroapp.domain.SuperHeroesRepository
import com.plum.superheroapp.domain.model.SuperHeroModel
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