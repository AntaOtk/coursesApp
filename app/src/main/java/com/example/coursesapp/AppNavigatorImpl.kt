package com.example.coursesapp

import android.util.Log
import androidx.navigation.NavController
import com.example.common.AppNavigator

class AppNavigatorImpl() : AppNavigator {
    override fun navigateToHome(navController: NavController) {
        val koinStarted = org.koin.core.context.GlobalContext.getOrNull() != null
        Log.d("DEBUG_KOIN", "Is Koin started on Home: $koinStarted")
        navController.navigate(R.id.action_global_to_home)
    }
}
