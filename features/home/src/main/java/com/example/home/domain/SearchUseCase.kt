package com.example.home.domain

import com.example.common.models.Course
import com.example.common.ui.UiState
import kotlinx.coroutines.flow.Flow

interface SearchUseCase {
    fun getCourses(): Flow<UiState<List<Course>>>
}
