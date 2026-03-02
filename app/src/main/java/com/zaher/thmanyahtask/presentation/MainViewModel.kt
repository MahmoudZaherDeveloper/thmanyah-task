package com.zaher.thmanyahtask.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zaher.thmanyahtask.domain.model.HomeSection
import com.zaher.thmanyahtask.domain.usecase.GetHomeSectionsUseCase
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
    private val getHomeSectionsUseCase: GetHomeSectionsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<MainUiState>(MainUiState.Loading)
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    init {
        fetchHomeSections()
    }

    private fun fetchHomeSections() {
        viewModelScope.launch {
            getHomeSectionsUseCase()
                .onStart { _uiState.value = MainUiState.Loading }
                .catch { e -> _uiState.value = MainUiState.Error(e.message ?: "Unknown error") }
                .collect { sections ->
                    _uiState.value = MainUiState.Success(sections)
                }
        }
    }
}

sealed class MainUiState {
    data object Loading : MainUiState()
    data class Success(val sections: List<HomeSection>) : MainUiState()
    data class Error(val message: String) : MainUiState()
}
