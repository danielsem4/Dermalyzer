package org.dermalyzer.auth.domain.service

import org.dermalyzer.auth.domain.model.AuthTokens
import kotlin.uuid.Uuid

interface AuthService {
    suspend fun register(email: String, password: String, phoneNumber: String): AuthResult<AuthTokens>
    suspend fun login(email: String, password: String): AuthResult<AuthTokens>
    suspend fun refresh(refreshToken: String): AuthResult<AuthTokens>
    suspend fun me(userId: Uuid): AuthResult<UserResponse>
    suspend fun logout(refreshToken: String)
}

sealed interface AuthError {
    data object EmailAlreadyExists : AuthError
    data object InvalidCredentials : AuthError
    data object InvalidRefreshToken : AuthError
    data object UserNotFound : AuthError
}

sealed interface AuthResult<out T> {
    data class Success<T>(val data: T) : AuthResult<T>
    data class Failure(val error: AuthError) : AuthResult<Nothing>
}

data class UserResponse(
    val id: String,
    val email: String,
    val role: String,
    val createdAt: String,
)
