package org.dermalyzer.feature.auth.domain.repository

import org.dermalyzer.core.domain.util.DataError
import org.dermalyzer.core.domain.util.Result
import org.dermalyzer.feature.auth.domain.model.AuthTokens

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<AuthTokens, DataError>
    suspend fun register(email: String, password: String, phoneNumber: String): Result<AuthTokens, DataError>
}
