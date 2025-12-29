package com.example.common

import android.content.Context
import androidx.navigation.NavController

interface AppNavigator {
    fun navigateToHome(navController: NavController)
    fun openExternalUrl(context: Context, url: String)
}
