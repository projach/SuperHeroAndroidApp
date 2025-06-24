package com.plum.superheroapp.data

import com.plum.superheroapp.data.source.remote.MarvelApi
import com.plum.superheroapp.domain.SuperHeroesRepository
import com.plum.superheroapp.domain.model.SuperHeroModel
import com.plum.superheroapp.domain.model.SuperHeroesModel
import com.plum.superheroapp.domain.model.toModel
import javax.inject.Inject

class SuperHeroesRepositoryImpl @Inject constructor(
    private val marvelApi: MarvelApi
) : SuperHeroesRepository {
    override suspend fun fetchMarvelCharacters(
        timeStamp: Long,
        hash: String,
        apiKey: String,
        limit: Int,
        offset: Int
    ): SuperHeroesModel {
        val characters = marvelApi.getCharacters(
            timeStamp = timeStamp,
            hash = hash,
            apiKey = apiKey,
            limit = limit,
            offset = offset
        )
        if (characters.isSuccessful) {
            return characters.body()?.toModel() ?: SuperHeroesModel()
        } else {
            throw Exception("Call is not successful with error body: ${characters.errorBody()}")
        }
    }
}