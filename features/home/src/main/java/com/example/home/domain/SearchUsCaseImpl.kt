package com.example.home.domain

import com.example.common.models.Course
import com.example.common.ui.UiState
import com.example.home.data.repository.CoursesRepository
import kotlinx.coroutines.flow.Flow

class SearchUseCaseImpl(private val coursesRepository: CoursesRepository) : SearchUseCase {
    override fun getCourses(): Flow<UiState<List<Course>>> =
        coursesRepository.getCourses()
}
