package org.dermalyzer.feature.home.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dermalyzer.core.presentation.generated.resources.Res as CoreRes
import dermalyzer.core.presentation.generated.resources.app_name
import dermalyzer.core.presentation.generated.resources.menu
import dermalyzer.feature.home.presentation.generated.resources.Res
import dermalyzer.feature.home.presentation.generated.resources.search_placeholder
import org.dermalyzer.core.designsystem.components.input.DermalyzerTextField
import org.dermalyzer.core.designsystem.components.toast.DermalyzerToastMessage
import org.dermalyzer.core.designsystem.components.toast.ToastType
import org.dermalyzer.core.presentation.util.ObserveAsEvents
import org.dermalyzer.core.presentation.util.UiText
import org.dermalyzer.feature.home.presentation.components.RecentScansSection
import org.dermalyzer.feature.home.presentation.components.SmartScannerButton
import org.dermalyzer.feature.home.presentation.components.SubscriptionDialog
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToScanner: () -> Unit,
    onNavigateToProductAnalysis: (Long) -> Unit,
    onNavigateToAllScans: () -> Unit,
    onOpenDrawer: () -> Unit,
    viewModel: HomeViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    var toastMessage by remember { mutableStateOf<UiText?>(null) }
    var toastType by remember { mutableStateOf(ToastType.Normal) }

    ObserveAsEvents(viewModel.events) { event ->
        when (event) {
            HomeEvent.NavigateToScanner -> onNavigateToScanner()
            is HomeEvent.NavigateToProductAnalysis -> onNavigateToProductAnalysis(event.scanId)
            HomeEvent.NavigateToAllScans -> onNavigateToAllScans()
            HomeEvent.OpenDrawer -> onOpenDrawer()
            is HomeEvent.ShowError -> {
                toastMessage = event.message
                toastType = ToastType.Error
            }
        }
    }

    if (state.isSubscriptionDialogVisible) {
        SubscriptionDialog(
            plans = state.availablePlans,
            onPlanSelected = { planId ->
                viewModel.onAction(HomeAction.OnSubscriptionPlanSelected(planId))
            },
            onDismiss = {
                viewModel.onAction(HomeAction.OnDismissSubscriptionDialog)
            },
        )
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(stringResource(CoreRes.string.app_name)) },
                    navigationIcon = {
                        IconButton(onClick = { viewModel.onAction(HomeAction.OnMenuClicked) }) {
                            Icon(Icons.Default.Menu, contentDescription = stringResource(CoreRes.string.menu))
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                        titleContentColor = MaterialTheme.colorScheme.onSurface,
                    ),
                )
            },
        ) { paddingValues ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .background(MaterialTheme.colorScheme.background),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp),
            ) {
                item {
                    DermalyzerTextField(
                        value = state.searchQuery,
                        onValueChange = { viewModel.onAction(HomeAction.OnSearchQueryChanged(it)) },
                        placeholder = stringResource(Res.string.search_placeholder),
                        leadingIcon = Icons.Default.Search,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }

                item {
                    SmartScannerButton(
                        onClick = { viewModel.onAction(HomeAction.OnScanButtonClicked) },
                    )
                }

                item {
                    RecentScansSection(
                        recentScans = state.recentScans,
                        onScanClicked = { scanId ->
                            viewModel.onAction(HomeAction.OnRecentScanClicked(scanId))
                        },
                        onViewAllClicked = {
                            viewModel.onAction(HomeAction.OnViewAllScansClicked)
                        },
                    )
                }
            }
        }

        DermalyzerToastMessage(
            message = toastMessage?.asString(),
            type = toastType,
            onDismiss = { toastMessage = null },
        )
    }
}
