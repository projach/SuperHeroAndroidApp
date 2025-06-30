package com.plum.superheroapp.data.source.local

import android.util.Log
import com.plum.superheroapp.domain.DataResult
import com.plum.superheroapp.domain.asSuccess

inline fun <T> sqlResultAsDataResult(block: () -> T): DataResult<T> = try {
    block().asSuccess()
} catch (e: Exception){
    Log.d("database error", e.toString())
    DataResult.Error
}
