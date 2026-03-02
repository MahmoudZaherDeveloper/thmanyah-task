package com.zaher.thmanyahtask.data.repository

import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import com.zaher.thmanyahtask.data.remote.SearchApiService
import com.zaher.thmanyahtask.data.remote.SearchResponseDto
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

class SearchRepositoryImplTest {

    private lateinit var apiService: SearchApiService
    private lateinit var repository: SearchRepositoryImpl

    @Before
    fun setUp() {
        apiService = mockk()
        repository = SearchRepositoryImpl(apiService)
    }

    @Test
    fun `search emits mapped domain models when API call is successful`() = runTest {
        val mockResponse = SearchResponseDto(sections = emptyList())
        coEvery { apiService.search(any()) } returns mockResponse

        repository.search("query").test {
            val result = awaitItem()
            assertThat(result).isEmpty()
            awaitComplete()
        }
    }

    @Test
    fun `search throws exception when API call fails`() = runTest {
        val errorMessage = "Search Error"
        coEvery { apiService.search(any()) } throws RuntimeException(errorMessage)

        repository.search("query").test {
            val error = awaitError()
            assertThat(error.message).isEqualTo(errorMessage)
        }
    }
}
