package org.dermalyzer.feature.auth.domain.repository

import org.dermalyzer.core.domain.util.DataError
import org.dermalyzer.core.domain.util.Result
import org.dermalyzer.feature.auth.domain.model.LoginResult

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<LoginResult, DataError>
    suspend fun register(fullName: String, email: String, password: String, phoneNumber: String): Result<String, DataError>
}
