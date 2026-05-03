package org.dermalyzer.feature.auth.data.repository

import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import org.dermalyzer.core.data.networking.safeApiCall
import org.dermalyzer.core.domain.util.DataError
import org.dermalyzer.core.domain.util.Result
import org.dermalyzer.core.domain.util.map
import org.dermalyzer.feature.auth.data.dto.LoginRequestDto
import org.dermalyzer.feature.auth.data.dto.RegisterRequestDto
import org.dermalyzer.feature.auth.data.dto.TokenResponseDto
import org.dermalyzer.feature.auth.domain.model.AuthTokens
import org.dermalyzer.feature.auth.domain.repository.AuthRepository

class KtorAuthRepository(
    private val httpClient: HttpClient,
) : AuthRepository {

    override suspend fun login(email: String, password: String): Result<AuthTokens, DataError> {
        return safeApiCall<TokenResponseDto> {
            httpClient.post("auth/login") {
                setBody(LoginRequestDto(email = email, password = password))
            }
        }.map { it.toAuthTokens() }
    }

    override suspend fun register(
        email: String,
        password: String,
        phoneNumber: String,
    ): Result<AuthTokens, DataError> {
        return safeApiCall<TokenResponseDto> {
            httpClient.post("auth/register") {
                setBody(
                    RegisterRequestDto(
                        email = email,
                        password = password,
                        phoneNumber = phoneNumber,
                    )
                )
            }
        }.map { it.toAuthTokens() }
    }

    private fun TokenResponseDto.toAuthTokens() = AuthTokens(
        accessToken = accessToken,
        refreshToken = refreshToken,
    )
}
