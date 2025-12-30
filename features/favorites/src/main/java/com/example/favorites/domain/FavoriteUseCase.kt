package com.example.favorites.domain

import com.example.common.models.Course
import com.example.common.ui.UiState
import kotlinx.coroutines.flow.Flow

interface FavoriteUseCase {
    fun getCourses(): Flow<UiState<List<Course>>>
    suspend fun deleteCourseFromFavorites(courseId: Int)
}
