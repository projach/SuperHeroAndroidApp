package gr.projach.superheroapp.data

import gr.projach.superheroapp.data.model.MarvelSuperHeroesDto
import gr.projach.superheroapp.data.model.SuperHeroDTO
import gr.projach.superheroapp.data.source.local.SuperHeroesSquadEntity
import gr.projach.superheroapp.domain.INVALID_INT
import gr.projach.superheroapp.domain.INVALID_STRING
import gr.projach.superheroapp.domain.model.SuperHeroModel
import gr.projach.superheroapp.domain.model.SuperHeroesModel

fun MarvelSuperHeroesDto.toModel() : SuperHeroesModel =
    SuperHeroesModel(
        offset = this.superHeroesData?.offset ?: INVALID_INT,
        limit = this.superHeroesData?.limit ?: INVALID_INT,
        superHeroes = this.superHeroesData?.superHeroes?.map { it.toModel() } ?: emptyList()
    )

private fun SuperHeroDTO.toModel(): SuperHeroModel {
    val url = "${
        this.thumbnail?.imgUrl?.replaceFirst(
            gr.projach.superheroapp.domain.HTTP,
            gr.projach.superheroapp.domain.HTTPS
        ) ?: gr.projach.superheroapp.domain.INVALID_STRING
    }.${this.thumbnail?.extension ?: gr.projach.superheroapp.domain.INVALID_STRING}"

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