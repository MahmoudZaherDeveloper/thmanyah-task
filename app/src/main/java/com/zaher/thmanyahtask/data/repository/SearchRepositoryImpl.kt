package com.zaher.thmanyahtask.data.repository

import com.zaher.thmanyahtask.data.mapper.toDomain
import com.zaher.thmanyahtask.data.remote.SearchApiService
import com.zaher.thmanyahtask.domain.model.ContentItem
import com.zaher.thmanyahtask.domain.repository.SearchRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class SearchRepositoryImpl @Inject constructor(
    private val searchApiService: SearchApiService
) : SearchRepository {
    override fun search(query: String): Flow<List<ContentItem>> = flow {
        val response = searchApiService.search(query)
        emit(response.map { it.toDomain() })
    }
}
