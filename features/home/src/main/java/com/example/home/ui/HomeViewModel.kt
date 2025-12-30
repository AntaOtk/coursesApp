package com.example.home.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.common.model.Course
import com.example.common.ui.UiState
import com.example.home.domain.SearchUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(private val searchUseCase: SearchUseCase) : ViewModel() {

    private val _state = MutableStateFlow<UiState<List<Course>>>(UiState.Loading)
    val state = _state.asStateFlow()

    private var searchJob: Job? = null

    init {
        searchCourses("")
    }

    fun searchCourses(query: String) {
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(300)
            searchUseCase.getCourses().collect { result ->
                _state.value = result
            }

        }
    }

    fun setFavorite() {
    }

    fun navigateToDetails() {
    }

    override fun onCleared() {
        super.onCleared()
        searchJob?.cancel()
    }
}
