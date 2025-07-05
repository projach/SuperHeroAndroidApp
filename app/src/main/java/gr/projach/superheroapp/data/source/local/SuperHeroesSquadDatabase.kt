package gr.projach.superheroapp.data.source.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [SuperHeroesSquadEntity::class], version = 1)
abstract class SuperHeroesSquadDatabase: RoomDatabase(){
    abstract val dao: SuperHeroesSquadDao
}