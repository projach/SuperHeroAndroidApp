package com.plum.superheroapp.domain.model

import com.plum.superheroapp.data.model.MarvelSuperHeroesDto
import com.plum.superheroapp.data.model.SuperHeroDTO
import com.plum.superheroapp.data.model.ThumbnailDTO

data class SuperHeroesModel(
    val offset: Int = INVALID_INT,
    val limit: Int = INVALID_INT,
    val superHero: List<SuperHeroModel> = listOf()
) {
    fun isValid() = (offset == INVALID_INT && limit == INVALID_INT && superHero.isNotEmpty())
}

data class SuperHeroModel(
    val id: Int = INVALID_INT,
    val name: String = INVALID_STRING,
    val description: String = INVALID_STRING,
    val thumbnail: ThumbnailModel = ThumbnailModel(),
)

data class ThumbnailModel(
    val imgUrl: String = INVALID_STRING
)

fun MarvelSuperHeroesDto.toModel() : SuperHeroesModel =
    SuperHeroesModel(
        offset = this.superHeroesData?.offset ?: INVALID_INT,
        limit = this.superHeroesData?.limit ?: INVALID_INT,
        superHero = this.superHeroesData?.superHeroes?.map { it.toModel() } ?: emptyList()
    )

private fun SuperHeroDTO.toModel(): SuperHeroModel =
    SuperHeroModel(
        id = this.id ?: INVALID_INT,
        name = this.name ?: INVALID_STRING,
        description = this.description ?: INVALID_STRING,
        thumbnail = this.thumbnail?.toModel() ?: ThumbnailModel()
    )

private fun ThumbnailDTO.toModel(): ThumbnailModel =
    ThumbnailModel(
        imgUrl = "${this.imgUrl?.replaceFirst("http://","https://") ?: INVALID_STRING}.${this.extension}"
    )


const val INVALID_STRING = ""
const val INVALID_INT = -1