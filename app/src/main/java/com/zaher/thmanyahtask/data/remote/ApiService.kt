package com.zaher.thmanyahtask.data.remote

import com.zaher.thmanyahtask.data.remote.model.CategoryDto
import retrofit2.http.GET

interface ApiService {
    @GET("categories")
    suspend fun getCategories(): List<CategoryDto>
}
