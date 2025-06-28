package com.plum.superheroapp.data

import com.plum.superheroapp.data.source.local.SuperHeroesSquadDao
import com.plum.superheroapp.data.source.local.SuperHeroesSquadEntity
import com.plum.superheroapp.data.source.remote.MarvelApi
import com.plum.superheroapp.domain.SuperHeroesRepository
import com.plum.superheroapp.domain.model.SuperHeroModel
import com.plum.superheroapp.domain.model.SuperHeroesModel
import com.plum.superheroapp.domain.model.toModel
import javax.inject.Inject

class SuperHeroesRepositoryImpl @Inject constructor(
    private val marvelApi: MarvelApi,
    private val superHeroesSquadDao: SuperHeroesSquadDao
) : SuperHeroesRepository {

    private val superHeroes: MutableList<SuperHeroModel> = mutableListOf()

    override suspend fun fetchMarvelCharacters(
        timeStamp: Long,
        hash: String,
        apiKey: String,
        limit: Int,
        offset: Int
    ): List<SuperHeroModel> {
        val characters = marvelApi.getCharacters(
            timeStamp = timeStamp,
            hash = hash,
            apiKey = apiKey,
            limit = limit,
            offset = offset,
            orderBy = "name"
        )
        if (characters.isSuccessful) {
            superHeroes.addAll(characters.body()?.toModel()?.superHeroes ?: SuperHeroesModel().superHeroes)
            return superHeroes
        } else {
            throw Exception("Call is not successful: ${characters.raw()}")
        }
    }

    override suspend fun setSquadSuperHero(
        id: Int,
        name: String,
        description: String,
        imgUrl: String
    ) {
        superHeroesSquadDao.insertFavoriteSuperHero(
            SuperHeroesSquadEntity(
                id = id,
                name = name,
                description = description,
                imgUrl = imgUrl
            )
        )
    }

    override suspend fun deleteSquadSuperHero(id: Int) {
        superHeroesSquadDao.removeFavoriteSuperHero(id)
    }

    override suspend fun getSuperHeroesSquad(): List<SuperHeroModel> {
        return superHeroesSquadDao.getFavoriteSuperHeroes().map { it.toModel() }
    }

    override suspend fun getIsSuperHeroInSquad(id: Int): Boolean {
        superHeroesSquadDao.getFavoriteSuperHeroes().forEach {
            if (it.id == id) return true
        }
        return false
    }
}