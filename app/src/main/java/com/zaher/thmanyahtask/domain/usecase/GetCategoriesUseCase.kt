package com.zaher.thmanyahtask.domain.usecase

import com.zaher.thmanyahtask.domain.model.Category
import com.zaher.thmanyahtask.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCategoriesUseCase @Inject constructor(
    private val repository: CategoryRepository
) {
    operator fun invoke(): Flow<List<Category>> {
        return repository.getCategories()
    }
}
