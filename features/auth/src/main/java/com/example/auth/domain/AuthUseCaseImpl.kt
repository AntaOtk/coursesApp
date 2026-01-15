package com.example.auth.domain

import kotlinx.coroutines.flow.flow

class AuthUseCaseImpl : AuthUseCase {
    override fun verify(
        login: String,
        password: String
    ) = flow {
        val isCorrect = login.isNotEmpty() && login.trim().isValidEmail() && password.isNotEmpty()
        emit(isCorrect)
    }

    private fun String.isValidEmail(): Boolean = matches(Regex("^[a-zA-Z0-9._-]+@[a-zA-z0-9._-]+\\.[a-zA-Z]{2,}$"))
}
