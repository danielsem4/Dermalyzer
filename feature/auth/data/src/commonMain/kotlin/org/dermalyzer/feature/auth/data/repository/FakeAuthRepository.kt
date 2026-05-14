package org.dermalyzer.feature.auth.data.repository

import kotlinx.coroutines.delay
import org.dermalyzer.core.domain.util.DataError
import org.dermalyzer.core.domain.util.Result
import org.dermalyzer.feature.auth.domain.model.LoginResult
import org.dermalyzer.feature.auth.domain.model.User
import org.dermalyzer.feature.auth.domain.repository.AuthRepository

class FakeAuthRepository : AuthRepository {

    override suspend fun login(email: String, password: String): Result<LoginResult, DataError> {
        delay(1000L)
        return Result.Success(
            LoginResult(
                token = "fake-jwt-token",
                user = fakeUser(),
            )
        )
    }

    override suspend fun register(fullName: String, email: String, password: String, phoneNumber: String): Result<String, DataError> {
        delay(1000L)
        return if (email == "taken@test.com") {
            Result.Failure(DataError.Remote.CONFLICT)
        } else {
            Result.Success("Verification code sent to your email")
        }
    }

    private fun fakeUser() = User(
        id = 1,
        email = "test@test.com",
        name = "Test User",
        phoneNumber = "+1234567890",
    )
}
