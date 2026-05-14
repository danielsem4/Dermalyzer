package org.dermalyzer.feature.auth.presentation.register

import org.dermalyzer.core.presentation.util.UiText

data class RegisterState(
    val fullName: String = "",
    val email: String = "",
    val phoneNumber: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val isPasswordVisible: Boolean = false,
    val isConfirmPasswordVisible: Boolean = false,
    val isLoading: Boolean = false,
    val fullNameError: UiText? = null,
    val emailError: UiText? = null,
    val phoneNumberError: UiText? = null,
    val passwordError: UiText? = null,
    val confirmPasswordError: UiText? = null,
)
