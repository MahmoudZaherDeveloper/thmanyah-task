package com.zaher.thmanyahtask.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zaher.thmanyahtask.domain.model.ContentItem
import com.zaher.thmanyahtask.domain.repository.SearchRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchRepository: SearchRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _uiState = MutableStateFlow<SearchUiState>(SearchUiState.Idle)
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()

    @OptIn(FlowPreview::class)
    val searchResults: StateFlow<SearchUiState> = _searchQuery
        .debounce(200)
        .distinctUntilChanged()
        .flatMapLatest { query ->
            if (query.isBlank()) {
                flowOf(SearchUiState.Idle)
            } else {
                searchRepository.search(query)
                    .map { SearchUiState.Success(it) }
                    .onStart { emit(SearchUiState.Loading) }
                    .catch { e -> emit(SearchUiState.Error(e.message ?: "Unknown error")) }
            }
        }
        .stateIn(viewModelScope, SharingStarted.Lazily, SearchUiState.Idle)

    fun onSearchQueryChange(newQuery: String) {
        _searchQuery.value = newQuery
    }
}

sealed class SearchUiState {
    data object Idle : SearchUiState()
    data object Loading : SearchUiState()
    data class Success(val results: List<ContentItem>) : SearchUiState()
    data class Error(val message: String) : SearchUiState()
}
