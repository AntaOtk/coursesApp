package com.example.home.di

import com.example.home.domain.SearchUseCase
import com.example.home.domain.SearchUseCaseImpl
import com.example.home.ui.HomeViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val homeModule = module {
    viewModel { HomeViewModel(get()) }
    single<SearchUseCase> {
        SearchUseCaseImpl(get())
    }
}
