package org.dermalyzer.feature.auth.data.repository

import io.ktor.client.HttpClient
import org.dermalyzer.core.data.networking.post
import org.dermalyzer.core.domain.util.DataError
import org.dermalyzer.core.domain.util.Result
import org.dermalyzer.core.domain.util.map
import org.dermalyzer.feature.auth.data.dto.LoginRequestDto
import org.dermalyzer.feature.auth.data.dto.LoginResponseDto
import org.dermalyzer.feature.auth.data.dto.RegisterRequestDto
import org.dermalyzer.feature.auth.data.dto.RegisterResponseDto
import org.dermalyzer.feature.auth.data.dto.UserDto
import org.dermalyzer.feature.auth.domain.model.LoginResult
import org.dermalyzer.feature.auth.domain.model.User
import org.dermalyzer.feature.auth.domain.repository.AuthRepository

class KtorAuthRepository(
    private val httpClient: HttpClient,
) : AuthRepository {

    override suspend fun login(email: String, password: String): Result<LoginResult, DataError> {
        return httpClient.post<LoginRequestDto, LoginResponseDto>(
            route = "auth/login",
            body = LoginRequestDto(email = email, password = password),
        ).map { it.toLoginResult() }
    }

    override suspend fun register(
        fullName: String,
        email: String,
        password: String,
        phoneNumber: String,
    ): Result<String, DataError> {
        return httpClient.post<RegisterRequestDto, RegisterResponseDto>(
            route = "auth/register",
            body = RegisterRequestDto(
                fullName = fullName,
                email = email,
                password = password,
                phoneNumber = phoneNumber,
            ),
        ).map { it.message }
    }

    private fun LoginResponseDto.toLoginResult() = LoginResult(
        token = token,
        user = user.toUser(),
    )

    private fun UserDto.toUser() = User(
        id = id,
        email = email,
        name = name,
        phoneNumber = phoneNumber,
    )
}
