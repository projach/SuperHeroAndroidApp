package gr.projach.superheroapp.data

import gr.projach.superheroapp.data.source.local.SuperHeroesSquadDao
import gr.projach.superheroapp.data.source.local.SuperHeroesSquadEntity
import gr.projach.superheroapp.data.source.local.sqlResultAsDataResult
import gr.projach.superheroapp.data.source.remote.MarvelApi
import gr.projach.superheroapp.data.source.remote.apiCallAsDataResult
import gr.projach.superheroapp.domain.ApiUtils
import gr.projach.superheroapp.domain.DataResult
import gr.projach.superheroapp.domain.SuperHeroesRepository
import gr.projach.superheroapp.domain.mapSuccess
import gr.projach.superheroapp.domain.model.SuperHeroModel
import gr.projach.superheroapp.domain.onSuccess
import gr.projach.superheroapp.domain.toMd5
import javax.inject.Inject

class SuperHeroesRepositoryImpl @Inject constructor(
    private val marvelApi: MarvelApi,
    private val superHeroesSquadDao: SuperHeroesSquadDao
) : SuperHeroesRepository {

    private val superHeroesMap: MutableMap<Int, SuperHeroModel> = mutableMapOf()

    override suspend fun fetchMarvelCharacters(
        limit: Int,
        offset: Int
    ): DataResult<List<SuperHeroModel>> {
        val timeStamp = System.currentTimeMillis()
        val hash = "${ApiUtils.timestamp}${ApiUtils.privateApiKey}${ApiUtils.publicApiKey}".toMd5()

        return apiCallAsDataResult{
            marvelApi.getCharacters(
                timeStamp = timeStamp,
                hash = hash,
                apiKey = ApiUtils.publicApiKey,
                limit = limit,
                offset = offset,
                orderBy = "name"
            )
        }.onSuccess {
            val map = it?.toModel()?.superHeroes?.associateBy { hero -> hero.id } ?: emptyMap()
            if (map.values.isNotEmpty())
                superHeroesMap.putAll(map)
        }.mapSuccess {
            superHeroesMap.values.toList()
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

    override suspend fun deleteSquadSuperHero(id: Int){
        superHeroesSquadDao.removeFavoriteSuperHero(id)
    }

    override suspend fun getSuperHeroesSquad(): DataResult<List<SuperHeroModel>> {
        return sqlResultAsDataResult {
            superHeroesSquadDao.getFavoriteSuperHeroes().map { it.toModel() }
        }
    }

    override suspend fun getIsSuperHeroInSquad(id: Int): DataResult<Boolean> {
        return sqlResultAsDataResult {
            superHeroesSquadDao.getFavoriteSuperHeroes().forEach {
                if (it.id == id) return@sqlResultAsDataResult true
            }
            return@sqlResultAsDataResult false
        }
    }
}