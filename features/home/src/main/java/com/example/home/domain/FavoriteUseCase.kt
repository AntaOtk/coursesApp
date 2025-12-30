package com.example.home.domain

import com.example.common.models.Course

interface FavoriteUseCase {
    suspend fun setFavorite(course: Course, bool: Boolean)
}
