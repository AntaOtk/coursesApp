package com.example.home.domain

import com.example.common.model.Course
import com.example.common.ui.UiState
import com.example.network.repository.CoursesRepository
import kotlinx.coroutines.flow.Flow

class SearchUseCaseImpl(private val coursesRepository: CoursesRepository) : SearchUseCase {
    override fun getCourses(): Flow<UiState<List<Course>>> =
        coursesRepository.getCourses()
}
