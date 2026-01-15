package com.example.auth.ui

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.example.auth.domain.AuthUseCase
import com.example.common.AppNavigator
import kotlinx.coroutines.launch

class AuthViewModel(private val authUseCase: AuthUseCase, private val navigator: AppNavigator) :
    ViewModel() {
    private val _isCorrect = MutableLiveData(false)
    val isCorrect: LiveData<Boolean> = _isCorrect
    private var emeil: String = ""
    private var password: String = ""

    fun setEmail(text: String) {
        emeil = text.trim()
        verify(emeil, password)
    }

    fun setPassword(text: String) {
        password = text.trim()
        verify(emeil, password)
    }

    fun navigateToHome(navController: NavController) {
        navigator.navigateToHome(navController)
    }

    fun navigateToVK(context: Context) {
        navigator.openExternalUrl(context, "https://vk.com/")
    }

    fun navigateToOk(context: Context) {
        navigator.openExternalUrl(context, "https://ok.ru/")
    }

    private fun verify(login: String, password: String) {
        viewModelScope.launch {
            authUseCase.verify(login, password).collect {
                _isCorrect.postValue(it)
            }
        }
    }
}
