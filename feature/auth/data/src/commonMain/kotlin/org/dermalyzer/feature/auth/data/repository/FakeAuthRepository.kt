package org.dermalyzer.feature.auth.data.repository

import kotlinx.coroutines.delay
import org.dermalyzer.core.domain.util.DataError
import org.dermalyzer.core.domain.util.Result
import org.dermalyzer.feature.auth.domain.model.AuthTokens
import org.dermalyzer.feature.auth.domain.repository.AuthRepository

class FakeAuthRepository : AuthRepository {

    override suspend fun login(email: String, password: String): Result<AuthTokens, DataError> {
        delay(1000L)
        return if (email == "test@test.com" && password == "password") {
            Result.Success(fakeTokens())
        } else {
            Result.Success(fakeTokens())
        }
    }

    override suspend fun register(email: String, password: String, phoneNumber: String): Result<AuthTokens, DataError> {
        delay(1000L)
        return if (email == "taken@test.com") {
            Result.Failure(DataError.Remote.CONFLICT)
        } else {
            Result.Success(fakeTokens())
        }
    }

    private fun fakeTokens() = AuthTokens(
        accessToken = "fake-access-token",
        refreshToken = "fake-refresh-token",
    )
}
