package com.example.coursesapp

import android.content.Context
import android.content.Intent
import androidx.core.net.toUri
import androidx.navigation.NavController
import com.example.common.AppNavigator

class AppNavigatorImpl() : AppNavigator {
    override fun navigateToHome(navController: NavController) {
        navController.navigate(R.id.action_global_to_home)
    }

    override fun openExternalUrl(context: Context, url: String) {
        val intent = Intent(Intent.ACTION_VIEW, url.toUri()).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    }
}
