package com.plum.superheroapp.domain.model

import com.plum.superheroapp.domain.INVALID_INT
import com.plum.superheroapp.domain.INVALID_STRING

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



