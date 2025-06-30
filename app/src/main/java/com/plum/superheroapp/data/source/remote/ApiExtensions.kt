package com.plum.superheroapp.data.source.remote

import com.plum.superheroapp.domain.DataResult
import com.plum.superheroapp.domain.asSuccess
import retrofit2.Response

inline fun <T> apiCallAsDataResult(block: () -> Response<T>): DataResult<T> {
    val response = block()
    return if(response.isSuccessful) response.body()?.asSuccess() ?: DataResult.Error
    else DataResult.Error
}