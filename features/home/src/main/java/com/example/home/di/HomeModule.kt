package com.example.home.di

import com.example.home.data.repository.CoursesRepository
import com.example.home.data.repository.CoursesRepositoryImpl
import com.example.home.domain.FavoriteUseCase
import com.example.home.domain.FavoriteUseCaseImpl
import com.example.home.domain.SearchUseCase
import com.example.home.domain.SearchUseCaseImpl
import com.example.home.ui.HomeViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val homeModule = module {
    viewModel { HomeViewModel(get(), get()) }
    single<SearchUseCase> {
        SearchUseCaseImpl(get())
    }
    single<FavoriteUseCase> {
        FavoriteUseCaseImpl(get())
    }
    single<CoursesRepository> { CoursesRepositoryImpl(get(), get()) }
}
