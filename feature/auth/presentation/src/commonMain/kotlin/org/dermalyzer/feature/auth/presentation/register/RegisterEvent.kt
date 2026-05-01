package org.dermalyzer.feature.auth.presentation.register

import org.dermalyzer.core.presentation.util.UiText

sealed interface RegisterEvent {
    data object NavigateToHome : RegisterEvent
    data object NavigateToLogin : RegisterEvent
    data class ShowError(val message: UiText) : RegisterEvent
}
