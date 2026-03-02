package com.zaher.thmanyahtask.data.remote

import com.zaher.thmanyahtask.data.remote.model.ContentDto
import retrofit2.http.GET
import retrofit2.http.Query

interface SearchApiService {
    @GET("search")
    suspend fun search(@Query("q") query: String): List<ContentDto>
}

data class SearchResponse(
    val results: List<ContentDto>
)
