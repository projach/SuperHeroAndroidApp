package gr.projach.superheroapp.domain

import com.plum.superheroapp.BuildConfig
import java.security.MessageDigest

object ApiUtils{
    fun getMd5Hash(value: String): String {
        val md = MessageDigest.getInstance(MD5_ENCRYPTION)
        return md.digest(value.toByteArray()).joinToString("") { "%02x".format(it) }
    }

    val timestamp: Long get() = System.currentTimeMillis()
    val privateApiKey: String get() = BuildConfig.PRIVATE_API_KEY
    val publicApiKey: String get() = BuildConfig.PUBLIC_API_KEY
}

fun String.toMd5() = ApiUtils.getMd5Hash(this)