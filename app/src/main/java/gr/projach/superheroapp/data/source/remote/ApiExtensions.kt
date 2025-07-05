package gr.projach.superheroapp.data.source.remote

import gr.projach.superheroapp.domain.DataResult
import gr.projach.superheroapp.domain.asSuccess
import retrofit2.Response

inline fun <T> apiCallAsDataResult(block: () -> Response<T>): DataResult<T> {
    val response = block()
    return if(response.isSuccessful) response.body()?.asSuccess() ?: DataResult.Error
    else DataResult.Error
}