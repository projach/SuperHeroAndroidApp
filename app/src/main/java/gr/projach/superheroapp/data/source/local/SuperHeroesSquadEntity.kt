package gr.projach.superheroapp.data.source.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class SuperHeroesSquadEntity(
    @PrimaryKey
    val id: Int,
    val name: String,
    val description: String,
    val imgUrl: String
)