package gr.projach.superheroapp.data.source.local

import android.util.Log
import gr.projach.superheroapp.domain.DataResult
import gr.projach.superheroapp.domain.asSuccess

inline fun <T> sqlResultAsDataResult(block: () -> T): DataResult<T> = try {
    block().asSuccess()
} catch (e: Exception){
    Log.d("database error", e.toString())
    DataResult.Error
}
