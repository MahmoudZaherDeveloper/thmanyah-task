package com.zaher.thmanyahtask.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zaher.thmanyahtask.domain.model.HomeSection
import com.zaher.thmanyahtask.domain.repository.SearchRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchRepository: SearchRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    @OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<SearchUiState> = _searchQuery
        .debounce(200)
        .distinctUntilChanged()
        .flatMapLatest { query ->
            if (query.isBlank()) {
                flowOf(SearchUiState.Idle)
            } else {
                searchRepository.search(query)
                    .map<List<HomeSection>, SearchUiState> { SearchUiState.Success(it) }
                    .onStart { emit(SearchUiState.Loading) }
                    .catch { e -> emit(SearchUiState.Error(e.message ?: "Unknown error")) }
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), SearchUiState.Idle)

    fun onSearchQueryChange(newQuery: String) {
        _searchQuery.value = newQuery
    }
}

sealed class SearchUiState {
    data object Idle : SearchUiState()
    data object Loading : SearchUiState()
    data class Success(val sections: List<HomeSection>) : SearchUiState()
    data class Error(val message: String) : SearchUiState()
}
