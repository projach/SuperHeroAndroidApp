package gr.projach.superheroapp

import kotlinx.serialization.Serializable

@Serializable
object SuperHeroesList

@Serializable
data class SuperHeroDetails(
    val id: Int,
    val name: String,
    val description: String,
    val imgUrl: String,
)