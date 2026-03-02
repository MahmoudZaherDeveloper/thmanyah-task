package com.zaher.thmanyahtask.data.remote

import com.zaher.thmanyahtask.data.remote.model.HomeSectionsDto
import retrofit2.http.GET

interface ApiService {
    @GET("home_sections")
    suspend fun getHomeSections(): HomeSectionsDto
}
