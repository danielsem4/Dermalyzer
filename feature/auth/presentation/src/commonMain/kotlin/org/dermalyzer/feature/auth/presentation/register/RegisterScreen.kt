package org.dermalyzer.feature.auth.presentation.register

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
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
import dermalyzer.core.presentation.generated.resources.apple
import dermalyzer.core.presentation.generated.resources.confirm_password
import dermalyzer.core.presentation.generated.resources.email
import dermalyzer.core.presentation.generated.resources.full_name
import dermalyzer.core.presentation.generated.resources.google
import dermalyzer.core.presentation.generated.resources.hide_password
import dermalyzer.core.presentation.generated.resources.login
import dermalyzer.core.presentation.generated.resources.or_continue_with
import dermalyzer.core.presentation.generated.resources.password
import dermalyzer.core.presentation.generated.resources.phone_number
import dermalyzer.core.presentation.generated.resources.show_password
import dermalyzer.feature.auth.presentation.generated.resources.Res
import dermalyzer.feature.auth.presentation.generated.resources.create_account
import dermalyzer.feature.auth.presentation.generated.resources.create_account_subtitle
import dermalyzer.feature.auth.presentation.generated.resources.dermalyzer_logo
import dermalyzer.feature.auth.presentation.generated.resources.have_account_prompt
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
fun RegisterScreen(
    onNavigateToLogin: () -> Unit,
    viewModel: RegisterViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    var toastMessage by remember { mutableStateOf<UiText?>(null) }
    var toastType by remember { mutableStateOf(ToastType.Normal) }

    ObserveAsEvents(viewModel.events) { event ->
        when (event) {
            is RegisterEvent.ShowSuccess -> {
                toastMessage = event.message
                toastType = ToastType.Success
            }
            RegisterEvent.NavigateToLogin -> onNavigateToLogin()
            is RegisterEvent.ShowError -> {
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
            text = stringResource(Res.string.create_account),
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground,
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = stringResource(Res.string.create_account_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        Spacer(modifier = Modifier.height(40.dp))

        // Input Form
        DermalyzerTextField(
            value = state.fullName,
            onValueChange = { viewModel.onAction(RegisterAction.OnFullNameChanged(it)) },
            placeholder = stringResource(CoreRes.string.full_name),
            leadingIcon = Icons.Default.Person,
            errorMessage = state.fullNameError?.asString(),
        )

        Spacer(modifier = Modifier.height(16.dp))

        DermalyzerTextField(
            value = state.email,
            onValueChange = { viewModel.onAction(RegisterAction.OnEmailChanged(it)) },
            placeholder = stringResource(CoreRes.string.email),
            leadingIcon = Icons.Default.Email,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            errorMessage = state.emailError?.asString(),
        )

        Spacer(modifier = Modifier.height(16.dp))

        DermalyzerTextField(
            value = state.phoneNumber,
            onValueChange = { viewModel.onAction(RegisterAction.OnPhoneNumberChanged(it)) },
            placeholder = stringResource(CoreRes.string.phone_number),
            leadingIcon = Icons.Default.Phone,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            errorMessage = state.phoneNumberError?.asString(),
        )

        Spacer(modifier = Modifier.height(16.dp))

        DermalyzerTextField(
            value = state.password,
            onValueChange = { viewModel.onAction(RegisterAction.OnPasswordChanged(it)) },
            placeholder = stringResource(CoreRes.string.password),
            leadingIcon = Icons.Default.Lock,
            trailingIcon = {
                IconButton(onClick = { viewModel.onAction(RegisterAction.OnTogglePasswordVisibility) }) {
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

        Spacer(modifier = Modifier.height(16.dp))

        DermalyzerTextField(
            value = state.confirmPassword,
            onValueChange = { viewModel.onAction(RegisterAction.OnConfirmPasswordChanged(it)) },
            placeholder = stringResource(CoreRes.string.confirm_password),
            leadingIcon = Icons.Default.Lock,
            trailingIcon = {
                IconButton(onClick = { viewModel.onAction(RegisterAction.OnToggleConfirmPasswordVisibility) }) {
                    Icon(
                        imageVector = if (state.isConfirmPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        contentDescription = stringResource(
                            if (state.isConfirmPasswordVisible) CoreRes.string.hide_password else CoreRes.string.show_password,
                        ),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            },
            visualTransformation = if (!state.isConfirmPasswordVisible) PasswordVisualTransformation() else VisualTransformation.None,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            errorMessage = state.confirmPasswordError?.asString(),
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Register Button
        DermalyzerGradientButton(
            text = stringResource(Res.string.create_account),
            onClick = { viewModel.onAction(RegisterAction.OnRegisterClicked) },
            isLoading = state.isLoading,
            enabled = !state.isLoading,
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Social Sign-up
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
                onClick = { viewModel.onAction(RegisterAction.OnGoogleSignUpClicked) },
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
                onClick = { viewModel.onAction(RegisterAction.OnAppleSignUpClicked) },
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

        Spacer(modifier = Modifier.weight(1f))

        // Login Prompt
        DermalyzerAnnotatedClickableText(
            prefix = stringResource(Res.string.have_account_prompt),
            actionText = stringResource(CoreRes.string.login),
            onClick = { viewModel.onAction(RegisterAction.OnLoginClicked) },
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
