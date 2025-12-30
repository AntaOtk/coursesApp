package com.example.network.repository

import com.example.common.model.Course
import com.example.common.ui.UiState
import kotlinx.coroutines.flow.Flow

interface CoursesRepository {
    fun getCourses(): Flow<UiState<List<Course>>>
}
