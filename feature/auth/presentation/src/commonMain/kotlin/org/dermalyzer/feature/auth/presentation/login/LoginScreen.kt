package org.dermalyzer.feature.auth.presentation.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dermalyzer.core.presentation.generated.resources.Res as CoreRes
import dermalyzer.core.presentation.generated.resources.app_name
import dermalyzer.core.presentation.generated.resources.apple
import dermalyzer.core.presentation.generated.resources.email
import dermalyzer.core.presentation.generated.resources.google
import dermalyzer.core.presentation.generated.resources.hide_password
import dermalyzer.core.presentation.generated.resources.login
import dermalyzer.core.presentation.generated.resources.or_continue_with
import dermalyzer.core.presentation.generated.resources.password
import dermalyzer.core.presentation.generated.resources.show_password
import dermalyzer.feature.auth.presentation.generated.resources.Res
import dermalyzer.feature.auth.presentation.generated.resources.app_tagline
import dermalyzer.feature.auth.presentation.generated.resources.continue_as_guest
import dermalyzer.feature.auth.presentation.generated.resources.dermalyzer_logo
import dermalyzer.feature.auth.presentation.generated.resources.forgot_password
import dermalyzer.feature.auth.presentation.generated.resources.no_account_prompt
import dermalyzer.feature.auth.presentation.generated.resources.quick_signup
import org.dermalyzer.core.designsystem.components.button.DermalyzerGradientButton
import org.dermalyzer.core.designsystem.components.button.DermalyzerIconButton
import org.dermalyzer.core.designsystem.components.divider.DermalyzerTextDivider
import org.dermalyzer.core.designsystem.components.icon.DermalyzerGradientCircleIcon
import org.dermalyzer.core.designsystem.components.input.DermalyzerTextField
import org.dermalyzer.core.designsystem.components.text.DermalyzerAnnotatedClickableText
import org.dermalyzer.core.designsystem.components.toast.DermalyzerToastMessage
import org.dermalyzer.core.designsystem.components.toast.ToastType
import org.dermalyzer.core.presentation.util.ObserveAsEvents
import org.dermalyzer.core.presentation.util.UiText
import org.dermalyzer.feature.auth.presentation.components.AuthIcons
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun LoginScreen(
    onNavigateToHome: () -> Unit,
    onNavigateToRegister: () -> Unit,
    onNavigateToForgotPassword: () -> Unit,
    viewModel: LoginViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    var toastMessage by remember { mutableStateOf<UiText?>(null) }
    var toastType by remember { mutableStateOf(ToastType.Normal) }

    ObserveAsEvents(viewModel.events) { event ->
        when (event) {
            LoginEvent.NavigateToHome -> onNavigateToHome()
            LoginEvent.NavigateToRegister -> onNavigateToRegister()
            LoginEvent.NavigateToForgotPassword -> onNavigateToForgotPassword()
            is LoginEvent.ShowError -> {
                toastMessage = event.message
                toastType = ToastType.Error
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
        Spacer(modifier = Modifier.height(48.dp))

        // Welcome Section
        DermalyzerGradientCircleIcon(
            icon = Icons.Default.Spa,
            contentDescription = stringResource(Res.string.dermalyzer_logo),
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = stringResource(CoreRes.string.app_name),
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground,
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = stringResource(Res.string.app_tagline),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        Spacer(modifier = Modifier.height(40.dp))

        // Input Form
        DermalyzerTextField(
            value = state.email,
            onValueChange = { viewModel.onAction(LoginAction.OnEmailChanged(it)) },
            placeholder = stringResource(CoreRes.string.email),
            leadingIcon = Icons.Default.Email,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            errorMessage = state.emailError?.asString(),
        )

        Spacer(modifier = Modifier.height(16.dp))

        DermalyzerTextField(
            value = state.password,
            onValueChange = { viewModel.onAction(LoginAction.OnPasswordChanged(it)) },
            placeholder = stringResource(CoreRes.string.password),
            leadingIcon = Icons.Default.Lock,
            trailingIcon = {
                IconButton(onClick = { viewModel.onAction(LoginAction.OnTogglePasswordVisibility) }) {
                    Icon(
                        imageVector = if (state.isPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        contentDescription = stringResource(
                            if (state.isPasswordVisible) CoreRes.string.hide_password else CoreRes.string.show_password,
                        ),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            },
            visualTransformation = if (!state.isPasswordVisible) PasswordVisualTransformation() else VisualTransformation.None,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            errorMessage = state.passwordError?.asString(),
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Forgot Password
        Text(
            text = stringResource(Res.string.forgot_password),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .align(Alignment.End)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                ) { viewModel.onAction(LoginAction.OnForgotPasswordClicked) },
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Login Button
        DermalyzerGradientButton(
            text = stringResource(CoreRes.string.login),
            onClick = { viewModel.onAction(LoginAction.OnLoginClicked) },
            isLoading = state.isLoading,
            enabled = !state.isLoading,
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Social Login
        DermalyzerTextDivider(
            text = stringResource(CoreRes.string.or_continue_with),
            modifier = Modifier.fillMaxWidth(),
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            DermalyzerIconButton(
                text = stringResource(CoreRes.string.google),
                onClick = { viewModel.onAction(LoginAction.OnGoogleLoginClicked) },
                leadingContent = {
                    Image(
                        imageVector = AuthIcons.Google,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                    )
                },
                modifier = Modifier.weight(1f),
            )
            DermalyzerIconButton(
                text = stringResource(CoreRes.string.apple),
                onClick = { viewModel.onAction(LoginAction.OnAppleLoginClicked) },
                leadingContent = {
                    Image(
                        imageVector = AuthIcons.Apple,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                    )
                },
                modifier = Modifier.weight(1f),
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Continue as Guest
        Text(
            text = stringResource(Res.string.continue_as_guest),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                ) { viewModel.onAction(LoginAction.OnContinueAsGuestClicked) },
        )

        Spacer(modifier = Modifier.weight(1f))

        // Sign-up Prompt
        DermalyzerAnnotatedClickableText(
            prefix = stringResource(Res.string.no_account_prompt),
            actionText = stringResource(Res.string.quick_signup),
            onClick = { viewModel.onAction(LoginAction.OnSignUpClicked) },
            modifier = Modifier.padding(bottom = 32.dp),
        )
        }

        DermalyzerToastMessage(
            message = toastMessage?.asString(),
            type = toastType,
            onDismiss = { toastMessage = null },
        )
    }
}
