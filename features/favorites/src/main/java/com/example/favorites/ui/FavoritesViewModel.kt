package com.example.favorites.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.common.models.Course
import com.example.common.ui.UiState
import com.example.favorites.domain.FavoriteUseCase
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FavoritesViewModel(private val favoriteUseCase: FavoriteUseCase) : ViewModel() {
    private val _state = MutableStateFlow<UiState<List<Course>>>(UiState.Loading)
    val state = _state.asStateFlow()

    init {
        searchCourses("")
    }

    fun searchCourses(query: String) {
        viewModelScope.launch {
            delay(300)
            favoriteUseCase.getCourses().collect { result ->
                _state.value = result
            }
        }
    }

    fun setFavorite(course: Course) {
        viewModelScope.launch {
            favoriteUseCase.deleteCourseFromFavorites(course.id)
        }
    }

    fun navigateToDetails() {
    }
}
