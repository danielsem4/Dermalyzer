package org.dermalyzer.feature.auth.domain.model

data class LoginResult(
    val token: String,
    val user: User,
)
