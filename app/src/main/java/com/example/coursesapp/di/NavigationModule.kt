package com.example.coursesapp.di

import com.example.common.AppNavigator
import com.example.coursesapp.AppNavigatorImpl
import org.koin.dsl.module

val navigationModule = module {
    single<AppNavigator> { AppNavigatorImpl() }
}
