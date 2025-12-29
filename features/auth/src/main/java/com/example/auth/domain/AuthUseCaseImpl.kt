package com.example.auth.domain

import kotlinx.coroutines.flow.flow

class AuthUseCaseImpl : AuthUseCase {
    override fun verify(
        login: String,
        password: String
    ) = flow {
        val isCorrect = login.isNotEmpty() && android.util.Patterns.EMAIL_ADDRESS.matcher(login)
            .matches() && password.isNotEmpty()
        emit(isCorrect)
    }
}
