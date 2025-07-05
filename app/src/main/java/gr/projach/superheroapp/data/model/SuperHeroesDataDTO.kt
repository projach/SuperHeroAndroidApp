package gr.projach.superheroapp.data.model

import com.google.gson.annotations.SerializedName

data class MarvelSuperHeroesDto(
    @SerializedName("data") val superHeroesData: SuperHeroesDataDTO? = null
)

data class SuperHeroesDataDTO(
    @SerializedName("offset") val offset: Int? = null,
    @SerializedName("limit") val limit: Int? = null,
    @SerializedName("results") val superHeroes: List<SuperHeroDTO>? = null
)

data class SuperHeroDTO(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("thumbnail") val thumbnail: ThumbnailDTO? = null,
)

data class ThumbnailDTO(
    @SerializedName("path") val imgUrl: String? = null,
    @SerializedName("extension") val extension: String? = null
)