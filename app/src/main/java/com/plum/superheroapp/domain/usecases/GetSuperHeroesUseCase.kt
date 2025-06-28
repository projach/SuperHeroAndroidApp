package com.plum.superheroapp.domain.usecases

import com.plum.superheroapp.domain.SuperHeroesRepository
import com.plum.superheroapp.domain.model.SuperHeroModel
import java.security.MessageDigest
import javax.inject.Inject

class GetSuperHeroesUseCase @Inject constructor(
    private val repository: SuperHeroesRepository
) {
    suspend fun invoke(
        privateApiKey: String,
        publicApiKey: String,
        limit: Int,
        offset: Int
    ): List<SuperHeroModel> {
        val timeStamp = System.currentTimeMillis()
        val md = MessageDigest.getInstance("MD5")
        val hash = md.digest("$timeStamp$privateApiKey$publicApiKey".toByteArray()).joinToString("") { "%02x".format(it) }
        return repository.fetchMarvelCharacters(
            timeStamp = timeStamp,
            hash = hash,
            apiKey = publicApiKey,
            limit = limit,
            offset = offset
        )
    }
}