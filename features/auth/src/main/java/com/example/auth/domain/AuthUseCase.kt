package com.example.auth.domain

import kotlinx.coroutines.flow.Flow

interface AuthUseCase {
    fun verify(login: String, password: String): Flow<Boolean>
}
