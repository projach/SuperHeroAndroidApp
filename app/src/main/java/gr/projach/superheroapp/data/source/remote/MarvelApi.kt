package gr.projach.superheroapp.data.source.remote

import gr.projach.superheroapp.data.model.MarvelSuperHeroesDto
import gr.projach.superheroapp.domain.GET_CHARACTERS
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface MarvelApi {
    @GET(GET_CHARACTERS)
    suspend fun getCharacters(
        @Query("ts") timeStamp: Long,
        @Query("hash") hash: String,
        @Query("apikey") apiKey: String,
        @Query("limit") limit: Int,
        @Query("offset") offset: Int,
        @Query("orderBy") orderBy: String
    ): Response<MarvelSuperHeroesDto>
}