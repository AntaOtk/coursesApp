package com.example.favorites.di

import com.example.favorites.domain.FavoriteUseCase
import com.example.favorites.domain.FavoriteUseCaseImpl
import com.example.favorites.data.repository.CoursesRepository
import com.example.favorites.data.repository.CoursesRepositoryImpl
import com.example.favorites.ui.FavoritesViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val favoritesModule = module {
    viewModel { FavoritesViewModel(get()) }
    single<FavoriteUseCase> {
        FavoriteUseCaseImpl(get())
    }
    single<CoursesRepository> { CoursesRepositoryImpl(get()) }
}
