package com.zaher.thmanyahtask.data.repository

import com.zaher.thmanyahtask.data.mapper.toDomain
import com.zaher.thmanyahtask.data.remote.ApiService
import com.zaher.thmanyahtask.domain.model.HomeSection
import com.zaher.thmanyahtask.domain.repository.HomeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class HomeRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : HomeRepository {
    override fun getHomeSections(): Flow<List<HomeSection>> = flow {
        val response = apiService.getHomeSections()
        emit(response.sections.map { it.toDomain() })
    }
}
