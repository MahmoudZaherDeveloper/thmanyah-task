package com.zaher.thmanyahtask.data.repository

import com.zaher.thmanyahtask.data.mapper.toDomain
import com.zaher.thmanyahtask.data.remote.ApiService
import com.zaher.thmanyahtask.domain.model.Category
import com.zaher.thmanyahtask.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : CategoryRepository {
    override fun getCategories(): Flow<List<Category>> = flow {
        val dtos = apiService.getCategories()
        emit(dtos.map { it.toDomain() })
    }
}
