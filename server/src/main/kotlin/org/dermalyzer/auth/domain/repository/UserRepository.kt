package org.dermalyzer.auth.domain.repository

import org.dermalyzer.auth.domain.model.User
import org.dermalyzer.auth.domain.model.UserRole
import kotlin.uuid.Uuid

interface UserRepository {
    suspend fun findById(id: Uuid): User?
    suspend fun findByEmail(email: String): User?
    suspend fun create(email: String, hashedPassword: String, phoneNumber: String, role: UserRole): User
    suspend fun existsByEmail(email: String): Boolean
    suspend fun existsByRole(role: UserRole): Boolean
}
