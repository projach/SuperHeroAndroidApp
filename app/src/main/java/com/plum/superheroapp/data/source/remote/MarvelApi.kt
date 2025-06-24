package com.plum.superheroapp.data.source.remote

import com.plum.superheroapp.data.model.SuperHeroesDTO
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface MarvelApi {
    @GET("/v1/public/characters")
    suspend fun getCharacters(
        @Query("ts") timeStamp: Long,
        @Query("hash") hash: String,
        @Query("apiKey") apiKey: String,
        @Query("limit") limit: Int,
        @Query("offset") offset: Int
    ): Response<SuperHeroesDTO>
}