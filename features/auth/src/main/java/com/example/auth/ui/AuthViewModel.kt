package com.example.auth.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.navigation.NavController
import com.example.auth.domain.AuthUseCase
import com.example.common.AppNavigator

class AuthViewModel(private val authUseCase: AuthUseCase, private val navigator: AppNavigator) :
    ViewModel() {
    fun navigateToHome(navController: NavController) {
        val koinStarted = org.koin.core.context.GlobalContext.getOrNull() != null
        Log.d("DEBUG_KOIN", "Is Koin started on Home: $koinStarted")
        navigator.navigateToHome(navController)
    }
}
