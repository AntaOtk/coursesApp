package com.example.favorites.domain

import com.example.common.models.Course
import com.example.common.ui.UiState
import com.example.favorites.data.repository.CoursesRepository
import kotlinx.coroutines.flow.Flow

class FavoriteUseCaseImpl(private val repository: CoursesRepository) : FavoriteUseCase {
    override fun getCourses(): Flow<UiState<List<Course>>> = repository.getCourses()

    override suspend fun deleteCourseFromFavorites(courseId: Int) {
            repository.deleteCourseFromFavorites(courseId)
    }
}
