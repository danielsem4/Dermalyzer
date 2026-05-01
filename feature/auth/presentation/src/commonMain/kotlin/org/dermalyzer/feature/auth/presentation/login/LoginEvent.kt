package org.dermalyzer.feature.auth.presentation.login

import org.dermalyzer.core.presentation.util.UiText

sealed interface LoginEvent {
    data object NavigateToHome : LoginEvent
    data object NavigateToRegister : LoginEvent
    data object NavigateToForgotPassword : LoginEvent
    data class ShowError(val message: UiText) : LoginEvent
}
