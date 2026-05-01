package org.dermalyzer.feature.auth.presentation.login

sealed interface LoginAction {
    data class OnEmailChanged(val email: String) : LoginAction
    data class OnPasswordChanged(val password: String) : LoginAction
    data object OnTogglePasswordVisibility : LoginAction
    data object OnLoginClicked : LoginAction
    data object OnForgotPasswordClicked : LoginAction
    data object OnGoogleLoginClicked : LoginAction
    data object OnAppleLoginClicked : LoginAction
    data object OnSignUpClicked : LoginAction
    data object OnContinueAsGuestClicked : LoginAction
}
