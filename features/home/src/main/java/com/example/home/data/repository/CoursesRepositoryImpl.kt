package com.example.home.data.repository

import android.util.Log
import com.example.common.models.Course
import com.example.common.ui.UiState
import com.example.database.dao.CourseDao
import com.example.database.models.CourseEntity
import com.example.database.models.toEntity
import com.example.network.api.CoursesApi
import com.example.network.modelsDto.CourseDto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import java.time.LocalDate

class CoursesRepositoryImpl(
    private val api: CoursesApi,
    private val dao: CourseDao
) : CoursesRepository {
    override fun getCourses(): Flow<UiState<List<Course>>> = flow {
        emit(UiState.Loading)
        try {
            val response = api.getCourses()
            val favoriteIds = dao.getFavoriteCourseIds().first().toSet()
            val domainData = response.courses.map { dto ->
                val course = mapToDomain(dto)
                course.copy(hasLike = favoriteIds.contains(course.id))
            }
            val entities = response.courses.map { dto ->
                CourseEntity(
                    id = dto.id,
                    title = dto.title,
                    text = dto.text,
                    price = dto.price.replace(" ", "").toIntOrNull() ?: 0,
                    rate = dto.rate.toDoubleOrNull() ?: 0.0,
                    startDate = LocalDate.parse(dto.startDate),
                    publishDate = LocalDate.parse(dto.publishDate),
                )
            }
            dao.syncWithRemote(entities)
            emit(UiState.Success(domainData))
        } catch (e: Exception) {
            emit(UiState.Error(e.localizedMessage ?: "Unknown Error"))
        }
    }.flowOn(Dispatchers.IO)

    override suspend fun insertCourseToFavorites(course: Course) {
        Log.d("DATABASE",course.toString())
        dao.insertCourse(course.toEntity())
    }

    override suspend fun deleteCourseFromFavorites(course: Course) {
        dao.deleteCourseById(course.id)
    }

    private fun mapToDomain(dto: CourseDto): Course {
        return Course(
            id = dto.id,
            title = dto.title,
            text = dto.text,
            price = dto.price.replace(" ", "").toIntOrNull() ?: 0,
            rate = dto.rate.toDoubleOrNull() ?: 0.0,
            startDate = LocalDate.parse(dto.startDate),
            publishDate = LocalDate.parse(dto.publishDate),
            hasLike = dto.hasLike
        )
    }
}
