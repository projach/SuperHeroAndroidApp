package com.plum.superheroapp.domain

import com.plum.superheroapp.domain.model.SuperHeroModel
import com.plum.superheroapp.domain.model.SuperHeroesModel

interface SuperHeroesRepository {
    suspend fun fetchMarvelCharacters(
        timeStamp: Long,
        hash: String,
        apiKey: String,
        limit: Int,
        offset: Int
    ) : SuperHeroesModel
}