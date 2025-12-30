package com.example.home.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.common.models.Course
import com.example.common.ui.UiState
import com.example.home.domain.FavoriteUseCase
import com.example.home.domain.SearchUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val searchUseCase: SearchUseCase,
    private val favoriteUseCase: FavoriteUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<UiState<List<Course>>>(UiState.Loading)
    val state = _state.asStateFlow()
    private val isSortedByDate = MutableStateFlow(false)
    private var searchJob: Job? = null

    init {
        searchCourses("")
    }

    fun searchCourses(query: String) {
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(300)
            searchUseCase.getCourses().collect { result ->
                _state.value = if (isSortedByDate.value) {
                    applySort(result)
                } else {
                    result
                }
            }
        }
    }

    fun setFavorite(course: Course) {
        viewModelScope.launch {
            favoriteUseCase.setFavorite(course, !course.hasLike)
            val currentState = _state.value
            if (currentState is UiState.Success) {
                val updatedList = currentState.data.map {
                    if (it.id == course.id) {
                        it.copy(hasLike = !it.hasLike)
                    } else {
                        it
                    }
                }
                _state.value = UiState.Success(updatedList)
            }
        }
    }

    fun sortCoursesByDate() {
        isSortedByDate.value = !isSortedByDate.value
        val currentState = _state.value
        if (currentState is UiState.Success) {
            _state.value = if (isSortedByDate.value) {
                applySort(currentState)
            } else {
                currentState
            }
        }
    }

    fun navigateToDetails() {
    }

    private fun applySort(state: UiState<List<Course>>): UiState<List<Course>> {
        return if (state is UiState.Success) {
            UiState.Success(state.data.sortedByDescending { it.publishDate })
        } else {
            state
        }
    }

    override fun onCleared() {
        super.onCleared()
        searchJob?.cancel()
    }
}
