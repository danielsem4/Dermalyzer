package org.dermalyzer.feature.auth.presentation.register

sealed interface RegisterAction {
    data class OnFullNameChanged(val fullName: String) : RegisterAction
    data class OnEmailChanged(val email: String) : RegisterAction
    data class OnPhoneNumberChanged(val phoneNumber: String) : RegisterAction
    data class OnPasswordChanged(val password: String) : RegisterAction
    data class OnConfirmPasswordChanged(val confirmPassword: String) : RegisterAction
    data object OnTogglePasswordVisibility : RegisterAction
    data object OnToggleConfirmPasswordVisibility : RegisterAction
    data object OnRegisterClicked : RegisterAction
    data object OnLoginClicked : RegisterAction
    data object OnGoogleSignUpClicked : RegisterAction
    data object OnAppleSignUpClicked : RegisterAction
}
