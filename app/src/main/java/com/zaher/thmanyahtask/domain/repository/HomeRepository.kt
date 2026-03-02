package com.zaher.thmanyahtask.domain.repository

import com.zaher.thmanyahtask.domain.model.HomeSection
import kotlinx.coroutines.flow.Flow

interface HomeRepository {
    fun getHomeSections(): Flow<List<HomeSection>>
}
