package org.dermalyzer.feature.auth.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.dermalyzer.core.domain.session.SessionStorage
import org.dermalyzer.core.domain.util.Result
import org.dermalyzer.core.presentation.util.UiText
import org.dermalyzer.core.presentation.util.toUiText
import org.dermalyzer.feature.auth.domain.repository.AuthRepository
import org.dermalyzer.feature.auth.domain.validator.AuthValidator

class LoginViewModel(
    private val authRepository: AuthRepository,
    private val sessionStorage: SessionStorage,
) : ViewModel() {

    private val _state = MutableStateFlow(LoginState())
    val state = _state.asStateFlow()

    private val _events = Channel<LoginEvent>()
    val events = _events.receiveAsFlow()

    fun onAction(action: LoginAction) {
        when (action) {
            is LoginAction.OnEmailChanged -> {
                _state.update { it.copy(email = action.email, emailError = null) }
            }
            is LoginAction.OnPasswordChanged -> {
                _state.update { it.copy(password = action.password, passwordError = null) }
            }
            LoginAction.OnTogglePasswordVisibility -> {
                _state.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
            }
            LoginAction.OnLoginClicked -> login()
            LoginAction.OnForgotPasswordClicked -> {
                viewModelScope.launch {
                    _events.send(LoginEvent.NavigateToForgotPassword)
                }
            }
            LoginAction.OnGoogleLoginClicked -> {
                // Future: Google Sign-In
            }
            LoginAction.OnAppleLoginClicked -> {
                // Future: Apple Sign-In
            }
            LoginAction.OnSignUpClicked -> {
                viewModelScope.launch {
                    _events.send(LoginEvent.NavigateToRegister)
                }
            }
            LoginAction.OnContinueAsGuestClicked -> {
                viewModelScope.launch {
                    _events.send(LoginEvent.NavigateToHome)
                }
            }
        }
    }

    private fun login() {
        val currentState = _state.value

        val isEmailValid = AuthValidator.validateEmail(currentState.email)
        val isPasswordValid = AuthValidator.validatePassword(currentState.password)

        if (!isEmailValid) {
            _state.update {
                it.copy(emailError = UiText.DynamicString("Please enter a valid email"))
            }
        }
        if (!isPasswordValid) {
            _state.update {
                it.copy(passwordError = UiText.DynamicString("Password must be at least 6 characters"))
            }
        }
        if (!isEmailValid || !isPasswordValid) return

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }

            when (val result = authRepository.login(currentState.email.trim(), currentState.password)) {
                is Result.Success -> {
                    sessionStorage.saveToken(result.data.token)
                    _events.send(LoginEvent.NavigateToHome)
                }
                is Result.Failure -> {
                    _events.send(LoginEvent.ShowError(result.error.toUiText()))
                }
            }

            _state.update { it.copy(isLoading = false) }
        }
    }
}
