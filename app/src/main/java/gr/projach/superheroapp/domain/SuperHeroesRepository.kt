package gr.projach.superheroapp.domain

import gr.projach.superheroapp.domain.model.SuperHeroModel

interface SuperHeroesRepository {
    suspend fun fetchMarvelCharacters(
        limit: Int,
        offset: Int
    ): DataResult<List<SuperHeroModel>>

    suspend fun setSquadSuperHero(
        id: Int,
        name: String,
        description: String,
        imgUrl: String
    )

    suspend fun deleteSquadSuperHero(
        id: Int
    )

    suspend fun getSuperHeroesSquad() : DataResult<List<SuperHeroModel>>

    suspend fun getIsSuperHeroInSquad(id: Int) : DataResult<Boolean>
}