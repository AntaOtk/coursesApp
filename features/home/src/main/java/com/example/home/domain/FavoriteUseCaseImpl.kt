package com.example.home.domain

import android.util.Log
import com.example.common.models.Course
import com.example.home.data.repository.CoursesRepository

class FavoriteUseCaseImpl(private val repository: CoursesRepository) : FavoriteUseCase {

    override suspend fun setFavorite(course: Course, bool: Boolean) {
        Log.d("DATABASE",bool.toString())
        if (bool) repository.insertCourseToFavorites(course)
        else
            repository.deleteCourseFromFavorites(course)
    }
}
