package com.example.network.repository

import android.util.Log
import com.example.common.model.Course
import com.example.common.ui.UiState
import com.example.network.api.CoursesApi
import com.example.network.modelsDto.CourseDto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import java.time.LocalDate

class CoursesRepositoryImpl(private val api: CoursesApi) : CoursesRepository {

    override fun getCourses(): Flow<UiState<List<Course>>> = flow {
        try {
            val response = api.getCourses()
            Log.e("COCOCO",response.toString())
            val domainData = response.courses.map { dto -> mapToDomain(dto) }
            emit(UiState.Success(domainData))
        } catch (e: Exception) {
            emit(UiState.Error(e.localizedMessage ?: "Unknown Error"))
        }
    }.flowOn(Dispatchers.IO)

    private fun mapToDomain(dto: CourseDto): Course {
        return Course(
            id = dto.id.toString(),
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
