package com.zaher.thmanyahtask.domain.repository

import com.zaher.thmanyahtask.domain.model.HomeSection
import kotlinx.coroutines.flow.Flow

interface SearchRepository {
    fun search(query: String): Flow<List<HomeSection>>
}
