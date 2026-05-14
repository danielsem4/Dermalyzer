package org.dermalyzer.feature.auth.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginRequestDto(
    val email: String,
    val password: String,
)

@Serializable
data class RegisterRequestDto(
    @SerialName("name")
    val fullName: String,
    val email: String,
    val password: String,
    val phoneNumber: String,
)

@Serializable
data class RegisterResponseDto(
    val otpToken: String,
    val message: String,
)

@Serializable
data class LoginResponseDto(
    val token: String,
    val user: UserDto,
)

@Serializable
data class UserDto(
    val id: Int,
    val email: String,
    val name: String,
    val phoneNumber: String,
    val role: String,
    val skinType: String? = null,
    val allergies: List<String> = emptyList(),
    val languagePreference: String = "en",
    val isActive: Boolean = true,
    val isEmailVerified: Boolean = false,
    val googleId: String? = null,
    val appleId: String? = null,
    val createdAt: String = "",
    val updatedAt: String = "",
)
