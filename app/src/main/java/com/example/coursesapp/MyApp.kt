package com.example.coursesapp

import android.app.Application
import com.example.account.di.accountModule
import com.example.auth.di.authModule
import com.example.coursesapp.di.navigationModule
import com.example.database.di.databaseModule
import com.example.favorites.di.favoritesModule
import com.example.home.di.homeModule
import com.example.network.di.networkModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class MyApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@MyApp)
            modules(
                listOf(
                    navigationModule,
                    databaseModule,
                    networkModule,
                    authModule,
                    homeModule,
                    accountModule,
                    favoritesModule
                )
            )
        }
    }
}
