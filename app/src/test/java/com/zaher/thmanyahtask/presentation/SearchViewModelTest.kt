package com.zaher.thmanyahtask.presentation

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import com.zaher.thmanyahtask.domain.model.ContentItem
import com.zaher.thmanyahtask.domain.repository.SearchRepository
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
class SearchViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    private lateinit var viewModel: SearchViewModel
    private lateinit var searchRepository: SearchRepository

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        searchRepository = mockk()
        viewModel = SearchViewModel(searchRepository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `onSearchQueryChange with blank query returns Idle state`() = runTest {
        viewModel.onSearchQueryChange("   ")

        viewModel.uiState.test {
            assertThat(awaitItem()).isInstanceOf(SearchUiState.Idle::class.java)
        }
    }

    @Test
    fun `search query triggers Loading then Success state`() = runTest {
        val query = "test"
        val mockResults = listOf(ContentItem("1", "Result 1", null, "url"))
        coEvery { searchRepository.search(query) } returns flowOf(mockResults)

        viewModel.uiState.test {
            // Initial Idle state
            assertThat(awaitItem()).isInstanceOf(SearchUiState.Idle::class.java)

            viewModel.onSearchQueryChange(query)
            
            // Advance past debounce
            advanceTimeBy(300)

            assertThat(awaitItem()).isInstanceOf(SearchUiState.Loading::class.java)
            val successState = awaitItem() as SearchUiState.Success
            assertThat(successState.results).isEqualTo(mockResults)
        }
    }

    @Test
    fun `search query triggers Loading then Error state`() = runTest {
        val query = "error"
        val errorMessage = "Network Error"
        coEvery { searchRepository.search(query) } returns flow { throw RuntimeException(errorMessage) }

        viewModel.uiState.test {
            assertThat(awaitItem()).isInstanceOf(SearchUiState.Idle::class.java)

            viewModel.onSearchQueryChange(query)
            advanceTimeBy(300)

            assertThat(awaitItem()).isInstanceOf(SearchUiState.Loading::class.java)
            val errorState = awaitItem() as SearchUiState.Error
            assertThat(errorState.message).isEqualTo(errorMessage)
        }
    }
    
    @Test
    fun `debounce waits 200ms before searching`() = runTest {
         val query1 = "first"
         val query2 = "second"
         coEvery { searchRepository.search(any()) } returns flowOf(emptyList())

         viewModel.uiState.test {
            assertThat(awaitItem()).isInstanceOf(SearchUiState.Idle::class.java)

            viewModel.onSearchQueryChange(query1)
            advanceTimeBy(100) // Less than debounce time

            viewModel.onSearchQueryChange(query2)
            advanceTimeBy(300) // More than debounce time

            // We expect Loading and then Success
            assertThat(awaitItem()).isInstanceOf(SearchUiState.Loading::class.java)
            assertThat(awaitItem()).isInstanceOf(SearchUiState.Success::class.java)
            
            // Ensure no more states are emitted
            expectNoEvents()
         }
    }
}
