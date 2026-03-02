package com.zaher.thmanyahtask.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zaher.thmanyahtask.domain.model.Category
import com.zaher.thmanyahtask.domain.usecase.GetCategoriesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val getCategoriesUseCase: GetCategoriesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<MainUiState>(MainUiState.Loading)
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    init {
        fetchCategories()
    }

    private fun fetchCategories() {
        viewModelScope.launch {
            getCategoriesUseCase()
                .onStart { _uiState.value = MainUiState.Loading }
                .catch { e -> _uiState.value = MainUiState.Error(e.message ?: "Unknown error") }
                .collect { categories ->
                    _uiState.value = MainUiState.Success(categories)
                }
        }
    }
}

sealed class MainUiState {
    object Loading : MainUiState()
    data class Success(val categories: List<Category>) : MainUiState()
    data class Error(val message: String) : MainUiState()
}
