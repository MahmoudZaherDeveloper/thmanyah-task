package com.zaher.thmanyahtask.presentation

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import com.zaher.thmanyahtask.domain.model.HomeSection
import com.zaher.thmanyahtask.domain.usecase.GetHomeSectionsUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@ExperimentalCoroutinesApi
class MainViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    private lateinit var getHomeSectionsUseCase: GetHomeSectionsUseCase

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        getHomeSectionsUseCase = mockk()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `fetchHomeSections triggers Loading then Success state`() = runTest {
        val mockSections = listOf(HomeSection("Section", "square", "podcast", 1, emptyList()))
        coEvery { getHomeSectionsUseCase() } returns flowOf(mockSections)

        val viewModel = MainViewModel(getHomeSectionsUseCase)

        viewModel.uiState.test {
            // First item is Loading
            assertThat(awaitItem()).isInstanceOf(MainUiState.Loading::class.java)
            
            // Second item is Success
            val state = awaitItem()
            assertThat(state).isInstanceOf(MainUiState.Success::class.java)
            assertThat((state as MainUiState.Success).sections).isEqualTo(mockSections)
        }
    }

    @Test
    fun `fetchHomeSections triggers Loading then Error state`() = runTest {
        val errorMessage = "API Error"
        coEvery { getHomeSectionsUseCase() } returns flow { throw RuntimeException(errorMessage) }

        val viewModel = MainViewModel(getHomeSectionsUseCase)

        viewModel.uiState.test {
            // First item is Loading
            assertThat(awaitItem()).isInstanceOf(MainUiState.Loading::class.java)

            // Second item is Error
            val state = awaitItem()
            assertThat(state).isInstanceOf(MainUiState.Error::class.java)
            assertThat((state as MainUiState.Error).message).isEqualTo(errorMessage)
        }
    }
}
