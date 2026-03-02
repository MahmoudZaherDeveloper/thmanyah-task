package com.zaher.thmanyahtask.domain.usecase

import com.zaher.thmanyahtask.domain.model.HomeSection
import com.zaher.thmanyahtask.domain.repository.HomeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetHomeSectionsUseCase @Inject constructor(
    private val repository: HomeRepository
) {
    operator fun invoke(): Flow<List<HomeSection>> {
        return repository.getHomeSections()
    }
}
