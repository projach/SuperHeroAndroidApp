package com.plum.superheroapp.domain.usecases

import com.plum.superheroapp.domain.SuperHeroesRepository
import com.plum.superheroapp.domain.model.SuperHeroModel
import com.plum.superheroapp.domain.model.SuperHeroesModel
import java.security.MessageDigest
import javax.inject.Inject

class GetSuperHeroesUseCase @Inject constructor(
    private val repository: SuperHeroesRepository
) {
    suspend fun invoke(
        timeStamp: Long,
        hash: String,
        privateApiKey: String,
        publicApiKey: String,
        limit: Int,
        offset: Int
    ): SuperHeroesModel =
        repository.fetchMarvelCharacters(
            timeStamp = timeStamp,
            hash = hash,
            apiKey = MessageDigest.getInstance("MD5").digest("$timeStamp$privateApiKey$publicApiKey".toByteArray()).toString(),
            limit = limit,
            offset = offset
        )
}