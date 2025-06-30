package com.plum.superheroapp.data

import com.plum.superheroapp.data.model.MarvelSuperHeroesDto
import com.plum.superheroapp.data.model.SuperHeroDTO
import com.plum.superheroapp.data.source.local.SuperHeroesSquadEntity
import com.plum.superheroapp.domain.HTTP
import com.plum.superheroapp.domain.HTTPS
import com.plum.superheroapp.domain.INVALID_INT
import com.plum.superheroapp.domain.INVALID_STRING
import com.plum.superheroapp.domain.model.SuperHeroModel
import com.plum.superheroapp.domain.model.SuperHeroesModel

fun MarvelSuperHeroesDto.toModel() : SuperHeroesModel =
    SuperHeroesModel(
        offset = this.superHeroesData?.offset ?: INVALID_INT,
        limit = this.superHeroesData?.limit ?: INVALID_INT,
        superHeroes = this.superHeroesData?.superHeroes?.map { it.toModel() } ?: emptyList()
    )

private fun SuperHeroDTO.toModel(): SuperHeroModel {
    val url = "${
        this.thumbnail?.imgUrl?.replaceFirst(
            HTTP,
            HTTPS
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