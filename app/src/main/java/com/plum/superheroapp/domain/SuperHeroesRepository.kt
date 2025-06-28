package com.plum.superheroapp.domain

import com.plum.superheroapp.domain.model.SuperHeroModel

interface SuperHeroesRepository {
    suspend fun fetchMarvelCharacters(
        timeStamp: Long,
        hash: String,
        apiKey: String,
        limit: Int,
        offset: Int
    ): List<SuperHeroModel>

    suspend fun setSquadSuperHero(
        id: Int,
        name: String,
        description: String,
        imgUrl: String
    )

    suspend fun deleteSquadSuperHero(
        id: Int
    )

    suspend fun getSuperHeroesSquad() : List<SuperHeroModel>

    suspend fun getIsSuperHeroInSquad(id: Int) : Boolean
}