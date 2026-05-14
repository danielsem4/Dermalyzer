package org.dermalyzer.feature.auth.domain.validator

object AuthValidator {

    private val EMAIL_REGEX = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
    private const val MIN_PASSWORD_LENGTH = 6
    private const val MIN_PHONE_LENGTH = 7

    private const val MIN_FULL_NAME_LENGTH = 2

    fun validateFullName(name: String): Boolean =
        name.trim().length >= MIN_FULL_NAME_LENGTH

    fun validateEmail(email: String): Boolean =
        email.isNotBlank() && EMAIL_REGEX.matches(email.trim())

    fun validatePassword(password: String): Boolean =
        password.length >= MIN_PASSWORD_LENGTH

    fun validatePhoneNumber(phone: String): Boolean {
        val cleaned = phone.trim().removePrefix("+")
        return cleaned.length >= MIN_PHONE_LENGTH && cleaned.all { it.isDigit() }
    }
}
