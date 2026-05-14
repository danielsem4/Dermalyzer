package org.dermalyzer.feature.auth.domain.model

data class User(
    val id: Int,
    val email: String,
    val name: String,
    val phoneNumber: String,
)
