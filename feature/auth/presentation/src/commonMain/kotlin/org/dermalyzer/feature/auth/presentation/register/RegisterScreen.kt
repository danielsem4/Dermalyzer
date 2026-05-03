package org.dermalyzer.feature.auth.presentation.register

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.collectLatest
import org.dermalyzer.core.designsystem.components.button.DermalyzerGradientButton
import org.dermalyzer.core.designsystem.components.button.DermalyzerIconButton
import org.dermalyzer.core.designsystem.components.divider.DermalyzerTextDivider
import org.dermalyzer.core.designsystem.components.icon.DermalyzerGradientCircleIcon
import org.dermalyzer.core.designsystem.components.input.DermalyzerTextField
import org.dermalyzer.core.designsystem.components.text.DermalyzerAnnotatedClickableText
import org.dermalyzer.feature.auth.presentation.components.AuthIcons
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun RegisterScreen(
    onNavigateToHome: () -> Unit,
    onNavigateToLogin: () -> Unit,
    viewModel: RegisterViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.events.collectLatest { event ->
            when (event) {
                RegisterEvent.NavigateToHome -> onNavigateToHome()
                RegisterEvent.NavigateToLogin -> onNavigateToLogin()
                is RegisterEvent.ShowError -> { /* Future: show snackbar */ }
            }
        }
    }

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
            contentDescription = "Dermalyzer Logo",
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Create Account",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground,
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Join Dermalyzer and discover what's in your products",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        Spacer(modifier = Modifier.height(40.dp))

        // Input Form
        DermalyzerTextField(
            value = state.email,
            onValueChange = { viewModel.onAction(RegisterAction.OnEmailChanged(it)) },
            placeholder = "Email",
            leadingIcon = Icons.Default.Email,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            errorMessage = state.emailError?.asString(),
        )

        Spacer(modifier = Modifier.height(16.dp))

        DermalyzerTextField(
            value = state.phoneNumber,
            onValueChange = { viewModel.onAction(RegisterAction.OnPhoneNumberChanged(it)) },
            placeholder = "Phone Number",
            leadingIcon = Icons.Default.Phone,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            errorMessage = state.phoneNumberError?.asString(),
        )

        Spacer(modifier = Modifier.height(16.dp))

        DermalyzerTextField(
            value = state.password,
            onValueChange = { viewModel.onAction(RegisterAction.OnPasswordChanged(it)) },
            placeholder = "Password",
            leadingIcon = Icons.Default.Lock,
            trailingIcon = {
                IconButton(onClick = { viewModel.onAction(RegisterAction.OnTogglePasswordVisibility) }) {
                    Icon(
                        imageVector = if (state.isPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        contentDescription = if (state.isPasswordVisible) "Hide password" else "Show password",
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
            placeholder = "Confirm Password",
            leadingIcon = Icons.Default.Lock,
            trailingIcon = {
                IconButton(onClick = { viewModel.onAction(RegisterAction.OnToggleConfirmPasswordVisibility) }) {
                    Icon(
                        imageVector = if (state.isConfirmPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        contentDescription = if (state.isConfirmPasswordVisible) "Hide password" else "Show password",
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
            text = "Create Account",
            onClick = { viewModel.onAction(RegisterAction.OnRegisterClicked) },
            isLoading = state.isLoading,
            enabled = !state.isLoading,
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Social Sign-up
        DermalyzerTextDivider(
            text = "Or continue with",
            modifier = Modifier.fillMaxWidth(),
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            DermalyzerIconButton(
                text = "Google",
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
                text = "Apple",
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
            prefix = "Already have an account? ",
            actionText = "Login",
            onClick = { viewModel.onAction(RegisterAction.OnLoginClicked) },
            modifier = Modifier.padding(bottom = 32.dp),
        )
    }
}
