package com.example.favorites.data.repository

import com.example.common.models.Course
import com.example.common.ui.UiState
import kotlinx.coroutines.flow.Flow

interface CoursesRepository {
    fun getCourses(): Flow<UiState<List<Course>>>
    suspend fun deleteCourseFromFavorites(courseId: Int)
}
