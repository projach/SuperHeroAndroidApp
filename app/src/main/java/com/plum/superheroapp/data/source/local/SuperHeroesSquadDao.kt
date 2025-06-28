package com.plum.superheroapp.data.source.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface SuperHeroesSquadDao {
    //maybe use flow
    @Query("SELECT * FROM superheroessquadentity")
    suspend fun getFavoriteSuperHeroes(): List<SuperHeroesSquadEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavoriteSuperHero(superHeroesSquadEntity: SuperHeroesSquadEntity)

    @Query("DELETE FROM superheroessquadentity WHERE id = :id")
    suspend fun removeFavoriteSuperHero(id: Int)
}