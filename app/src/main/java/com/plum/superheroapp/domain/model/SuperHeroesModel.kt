package com.plum.superheroapp.domain.model

import com.plum.superheroapp.data.model.MarvelSuperHeroesDto
import com.plum.superheroapp.data.model.SuperHeroDTO
import com.plum.superheroapp.data.source.local.SuperHeroesSquadEntity

data class SuperHeroesModel(
    val offset: Int = INVALID_INT,
    val limit: Int = INVALID_INT,
    val superHeroes: List<SuperHeroModel> = listOf()
) {
    fun isValid() = (offset == INVALID_INT && limit == INVALID_INT && superHeroes.isNotEmpty())
}

data class SuperHeroModel(
    val id: Int = INVALID_INT,
    val name: String = INVALID_STRING,
    val description: String = INVALID_STRING,
    val imgUrl: String = INVALID_STRING,
)

fun MarvelSuperHeroesDto.toModel() : SuperHeroesModel =
    SuperHeroesModel(
        offset = this.superHeroesData?.offset ?: INVALID_INT,
        limit = this.superHeroesData?.limit ?: INVALID_INT,
        superHeroes = this.superHeroesData?.superHeroes?.map { it.toModel() } ?: emptyList()
    )

//fun SuperHeroesDataDTO.toModel(): SuperHeroesModel =
//    SuperHeroesModel(
//        offset = this.offset ?: INVALID_INT,
//        limit = this.limit ?: INVALID_INT,
//        superHero = this.superHeroes?.map { it.toModel() } ?: emptyList()
//    )

private fun SuperHeroDTO.toModel(): SuperHeroModel {
    val url = "${
        this.thumbnail?.imgUrl?.replaceFirst(
            "http://",
            "https://"
        ) ?: INVALID_STRING
    }.${this.thumbnail?.extension ?: INVALID_STRING}"

    return SuperHeroModel(
        id = this.id ?: INVALID_INT,
        name = this.name ?: INVALID_STRING,
        description = this.description ?: INVALID_STRING,
        imgUrl = url
    )
}

fun SuperHeroesSquadEntity.toModel() : SuperHeroModel =
    SuperHeroModel(
        id = this.id,
        name = this.name,
        description = this.description,
        imgUrl = imgUrl
    )

const val INVALID_STRING = ""
const val INVALID_INT = -1