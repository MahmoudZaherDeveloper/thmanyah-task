package com.zaher.thmanyahtask.domain.repository

import com.zaher.thmanyahtask.domain.model.ContentItem
import kotlinx.coroutines.flow.Flow

interface SearchRepository {
    fun search(query: String): Flow<List<ContentItem>>
}
