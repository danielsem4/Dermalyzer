package org.dermalyzer.auth.domain.model

import java.time.LocalDateTime
import kotlin.uuid.Uuid

data class User(
    val id: Uuid,
    val email: String,
    val hashedPassword: String,
    val phoneNumber: String,
    val role: UserRole,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
)
