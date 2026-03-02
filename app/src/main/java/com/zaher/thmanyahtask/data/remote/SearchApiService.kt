package com.zaher.thmanyahtask.data.remote

import com.google.gson.annotations.SerializedName
import com.zaher.thmanyahtask.data.remote.model.ContentDto
import retrofit2.http.GET
import retrofit2.http.Query

interface SearchApiService {
    @GET("search")
    suspend fun search(@Query("q") query: String): SearchResponseDto
}

data class SearchResponseDto(
    @SerializedName("sections") val sections: List<SearchSectionDto>
)

data class SearchSectionDto(
    @SerializedName("name") val name: String,
    @SerializedName("type") val type: String,
    @SerializedName("content_type") val contentType: String,
    @SerializedName("order") val order: String, // Note: String in search API
    @SerializedName("content") val content: List<ContentDto>
)
