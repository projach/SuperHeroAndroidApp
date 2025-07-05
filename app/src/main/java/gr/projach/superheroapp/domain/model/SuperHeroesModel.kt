package gr.projach.superheroapp.domain.model

import gr.projach.superheroapp.domain.INVALID_INT
import gr.projach.superheroapp.domain.INVALID_STRING

data class SuperHeroesModel(
    val offset: Int = INVALID_INT,
    val limit: Int = INVALID_INT,
    val superHeroes: List<SuperHeroModel> = listOf()
)

data class SuperHeroModel(
    val id: Int = INVALID_INT,
    val name: String = INVALID_STRING,
    val description: String = INVALID_STRING,
    val imgUrl: String = INVALID_STRING,
)



