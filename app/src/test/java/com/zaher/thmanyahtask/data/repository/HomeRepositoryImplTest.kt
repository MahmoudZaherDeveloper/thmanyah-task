package com.zaher.thmanyahtask.data.repository

import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import com.zaher.thmanyahtask.data.remote.ApiService
import com.zaher.thmanyahtask.data.remote.model.HomeSectionsDto
import com.zaher.thmanyahtask.data.remote.model.PaginationDto
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

class HomeRepositoryImplTest {

    private lateinit var apiService: ApiService
    private lateinit var repository: HomeRepositoryImpl

    @Before
    fun setUp() {
        apiService = mockk()
        repository = HomeRepositoryImpl(apiService)
    }

    @Test
    fun `getHomeSections emits mapped domain models when API call is successful`() = runTest {
        val mockDto = HomeSectionsDto(
            sections = emptyList(),
            pagination = PaginationDto(null, 1)
        )
        coEvery { apiService.getHomeSections() } returns mockDto

        repository.getHomeSections().test {
            val result = awaitItem()
            assertThat(result).isEmpty()
            awaitComplete()
        }
    }

    @Test
    fun `getHomeSections throws exception when API call fails`() = runTest {
        val errorMessage = "Network Error"
        coEvery { apiService.getHomeSections() } throws RuntimeException(errorMessage)

        repository.getHomeSections().test {
            val error = awaitError()
            assertThat(error.message).isEqualTo(errorMessage)
        }
    }
}
