package org.dermalyzer.auth.domain.repository

import java.time.LocalDateTime
import kotlin.uuid.Uuid

interface RefreshTokenRepository {
    suspend fun store(userId: Uuid, tokenHash: String, expiresAt: LocalDateTime)
    suspend fun findByTokenHash(tokenHash: String): RefreshTokenRecord?
    suspend fun revokeByTokenHash(tokenHash: String)
    suspend fun revokeAllForUser(userId: Uuid)
}

data class RefreshTokenRecord(
    val id: Uuid,
    val userId: Uuid,
    val tokenHash: String,
    val expiresAt: LocalDateTime,
    val createdAt: LocalDateTime,
    val revoked: Boolean,
)
