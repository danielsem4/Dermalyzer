package org.dermalyzer.feature.auth.presentation.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.dermalyzer.core.domain.util.Result
import org.dermalyzer.core.presentation.util.UiText
import org.dermalyzer.core.presentation.util.toUiText
import org.dermalyzer.feature.auth.domain.repository.AuthRepository
import org.dermalyzer.feature.auth.domain.validator.AuthValidator

class RegisterViewModel(
    private val authRepository: AuthRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(RegisterState())
    val state = _state.asStateFlow()

    private val _events = Channel<RegisterEvent>()
    val events = _events.receiveAsFlow()

    fun onAction(action: RegisterAction) {
        when (action) {
            is RegisterAction.OnFullNameChanged -> {
                _state.update { it.copy(fullName = action.fullName, fullNameError = null) }
            }
            is RegisterAction.OnEmailChanged -> {
                _state.update { it.copy(email = action.email, emailError = null) }
            }
            is RegisterAction.OnPhoneNumberChanged -> {
                _state.update { it.copy(phoneNumber = action.phoneNumber, phoneNumberError = null) }
            }
            is RegisterAction.OnPasswordChanged -> {
                _state.update { it.copy(password = action.password, passwordError = null) }
            }
            is RegisterAction.OnConfirmPasswordChanged -> {
                _state.update { it.copy(confirmPassword = action.confirmPassword, confirmPasswordError = null) }
            }
            RegisterAction.OnTogglePasswordVisibility -> {
                _state.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
            }
            RegisterAction.OnToggleConfirmPasswordVisibility -> {
                _state.update { it.copy(isConfirmPasswordVisible = !it.isConfirmPasswordVisible) }
            }
            RegisterAction.OnRegisterClicked -> register()
            RegisterAction.OnLoginClicked -> {
                viewModelScope.launch {
                    _events.send(RegisterEvent.NavigateToLogin)
                }
            }
            RegisterAction.OnGoogleSignUpClicked -> {
                // Future: Google Sign-In
            }
            RegisterAction.OnAppleSignUpClicked -> {
                // Future: Apple Sign-In
            }
        }
    }

    private fun register() {
        val currentState = _state.value

        val isFullNameValid = AuthValidator.validateFullName(currentState.fullName)
        val isEmailValid = AuthValidator.validateEmail(currentState.email)
        val isPhoneValid = AuthValidator.validatePhoneNumber(currentState.phoneNumber)
        val isPasswordValid = AuthValidator.validatePassword(currentState.password)
        val doPasswordsMatch = currentState.password == currentState.confirmPassword

        if (!isFullNameValid) {
            _state.update {
                it.copy(fullNameError = UiText.DynamicString("Please enter your full name"))
            }
        }
        if (!isEmailValid) {
            _state.update {
                it.copy(emailError = UiText.DynamicString("Please enter a valid email"))
            }
        }
        if (!isPhoneValid) {
            _state.update {
                it.copy(phoneNumberError = UiText.DynamicString("Please enter a valid phone number"))
            }
        }
        if (!isPasswordValid) {
            _state.update {
                it.copy(passwordError = UiText.DynamicString("Password must be at least 6 characters"))
            }
        }
        if (!doPasswordsMatch) {
            _state.update {
                it.copy(confirmPasswordError = UiText.DynamicString("Passwords do not match"))
            }
        }
        if (!isFullNameValid || !isEmailValid || !isPhoneValid || !isPasswordValid || !doPasswordsMatch) return

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }

            when (val result = authRepository.register(currentState.fullName.trim(), currentState.email.trim(), currentState.password, currentState.phoneNumber.trim())) {
                is Result.Success -> {
                    _events.send(RegisterEvent.ShowSuccess(UiText.DynamicString(result.data)))
                    _events.send(RegisterEvent.NavigateToLogin)
                }
                is Result.Failure -> {
                    _events.send(RegisterEvent.ShowError(result.error.toUiText()))
                }
            }

            _state.update { it.copy(isLoading = false) }
        }
    }
}
