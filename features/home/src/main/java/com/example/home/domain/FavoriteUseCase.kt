package com.example.home.domain

interface FavoriteUseCase {
    fun setFavorite(id: String, bool: Boolean)
}
