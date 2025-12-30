package com.example.favorites.data.repository

import com.example.common.models.Course
import com.example.common.ui.UiState
import com.example.database.dao.CourseDao
import com.example.database.models.toDomain
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map

class CoursesRepositoryImpl(
    private val dao: CourseDao
) : CoursesRepository {
    override fun getCourses(): Flow<UiState<List<Course>>> = dao.getAllCourses()
        .distinctUntilChanged()
        .map { entities ->
            val domainCourses = entities.map { entity ->
                entity.toDomain()
            }
            UiState.Success(domainCourses) as UiState<List<Course>>
        }
        .catch { e ->
            emit(UiState.Error(e.localizedMessage ?: "Unknown Database Error"))
        }

    override suspend fun deleteCourseFromFavorites(courseId: Int) {
        dao.deleteCourseById(courseId)
    }
}
