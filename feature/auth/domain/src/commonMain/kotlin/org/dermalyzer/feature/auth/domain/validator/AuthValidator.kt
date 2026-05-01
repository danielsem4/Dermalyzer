package org.dermalyzer.feature.auth.domain.validator

object AuthValidator {

    private val EMAIL_REGEX = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
    private const val MIN_PASSWORD_LENGTH = 6

    fun validateEmail(email: String): Boolean =
        email.isNotBlank() && EMAIL_REGEX.matches(email.trim())

    fun validatePassword(password: String): Boolean =
        password.length >= MIN_PASSWORD_LENGTH
}
