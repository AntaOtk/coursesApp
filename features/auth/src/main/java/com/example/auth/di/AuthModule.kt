package com.example.auth.di

import com.example.auth.domain.AuthUseCase
import com.example.auth.domain.AuthUseCaseImpl
import com.example.auth.ui.AuthViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val authModule = module {
    viewModel { AuthViewModel(get(), get()) }
    single<AuthUseCase> { AuthUseCaseImpl() }
}
