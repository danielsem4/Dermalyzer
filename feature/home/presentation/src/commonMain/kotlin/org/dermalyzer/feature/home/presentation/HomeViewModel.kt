package org.dermalyzer.feature.home.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.dermalyzer.core.domain.util.Result
import org.dermalyzer.core.presentation.util.toUiText
import org.dermalyzer.feature.home.domain.repository.RecentScanRepository
import org.dermalyzer.feature.home.domain.repository.SubscriptionRepository

class HomeViewModel(
    private val recentScanRepository: RecentScanRepository,
    private val subscriptionRepository: SubscriptionRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(HomeState())
    val state = _state.asStateFlow()

    private val _events = Channel<HomeEvent>()
    val events = _events.receiveAsFlow()

    init {
        loadHomeData()
    }

    fun onAction(action: HomeAction) {
        when (action) {
            is HomeAction.OnSearchQueryChanged -> {
                _state.update { it.copy(searchQuery = action.query) }
            }
            HomeAction.OnScanButtonClicked -> handleScanButtonClick()
            HomeAction.OnMenuClicked -> {
                viewModelScope.launch { _events.send(HomeEvent.OpenDrawer) }
            }
            is HomeAction.OnRecentScanClicked -> {
                viewModelScope.launch {
                    _events.send(HomeEvent.NavigateToProductAnalysis(action.scanId))
                }
            }
            HomeAction.OnViewAllScansClicked -> {
                viewModelScope.launch { _events.send(HomeEvent.NavigateToAllScans) }
            }
            HomeAction.OnDismissSubscriptionDialog -> {
                _state.update { it.copy(isSubscriptionDialogVisible = false) }
            }
            is HomeAction.OnSubscriptionPlanSelected -> {
                // Future: trigger payment flow
                _state.update { it.copy(isSubscriptionDialogVisible = false) }
            }
        }
    }

    private fun loadHomeData() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }

            when (val result = recentScanRepository.getRecentScans()) {
                is Result.Success -> _state.update { it.copy(recentScans = result.data) }
                is Result.Failure -> _state.update { it.copy(error = result.error.toUiText()) }
            }

            when (val result = subscriptionRepository.getSubscriptionStatus()) {
                is Result.Success -> _state.update { it.copy(subscriptionStatus = result.data) }
                is Result.Failure -> _state.update { it.copy(error = result.error.toUiText()) }
            }

            when (val result = subscriptionRepository.getAvailablePlans()) {
                is Result.Success -> _state.update { it.copy(availablePlans = result.data) }
                is Result.Failure -> { /* Non-critical */ }
            }

            _state.update { it.copy(isLoading = false) }
        }
    }

    private fun handleScanButtonClick() {
        val currentStatus = _state.value.subscriptionStatus
        if (currentStatus.isSubscribed) {
            viewModelScope.launch { _events.send(HomeEvent.NavigateToScanner) }
        } else {
            _state.update { it.copy(isSubscriptionDialogVisible = true) }
        }
    }
}
