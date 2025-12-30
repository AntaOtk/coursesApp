package com.example.home.data.repository

import com.example.common.models.Course
import com.example.common.ui.UiState
import kotlinx.coroutines.flow.Flow

interface CoursesRepository {
    fun getCourses(): Flow<UiState<List<Course>>>
    suspend fun insertCourseToFavorites(course: Course)
    suspend fun deleteCourseFromFavorites(course: Course)
}
