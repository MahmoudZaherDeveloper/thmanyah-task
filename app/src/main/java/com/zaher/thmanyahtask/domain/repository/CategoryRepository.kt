package com.zaher.thmanyahtask.domain.repository

import com.zaher.thmanyahtask.domain.model.Category
import kotlinx.coroutines.flow.Flow

interface CategoryRepository {
    fun getCategories(): Flow<List<Category>>
}
