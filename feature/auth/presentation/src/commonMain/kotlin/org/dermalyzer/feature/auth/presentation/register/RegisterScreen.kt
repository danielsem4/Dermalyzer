package org.dermalyzer.feature.auth.presentation.register

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Spa
import org.dermalyzer.feature.auth.presentation.components.AuthIcons
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.collectLatest
import org.dermalyzer.core.designsystem.theme.SageGreen
import org.dermalyzer.feature.auth.presentation.components.AuthDivider
import org.dermalyzer.feature.auth.presentation.components.AuthGradientButton
import org.dermalyzer.feature.auth.presentation.components.AuthTextField
import org.dermalyzer.feature.auth.presentation.components.SocialLoginButton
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
        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(SageGreen, Color(0xFF6B8278)),
                    )
                ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Default.Spa,
                contentDescription = "Dermalyzer Logo",
                tint = Color.White,
                modifier = Modifier.size(36.dp),
            )
        }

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
        AuthTextField(
            value = state.email,
            onValueChange = { viewModel.onAction(RegisterAction.OnEmailChanged(it)) },
            placeholder = "Email",
            leadingIcon = Icons.Default.Email,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            error = state.emailError?.asString(),
        )

        Spacer(modifier = Modifier.height(16.dp))

        AuthTextField(
            value = state.password,
            onValueChange = { viewModel.onAction(RegisterAction.OnPasswordChanged(it)) },
            placeholder = "Password",
            leadingIcon = Icons.Default.Lock,
            isPassword = true,
            isPasswordVisible = state.isPasswordVisible,
            onTogglePasswordVisibility = { viewModel.onAction(RegisterAction.OnTogglePasswordVisibility) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            error = state.passwordError?.asString(),
        )

        Spacer(modifier = Modifier.height(16.dp))

        AuthTextField(
            value = state.confirmPassword,
            onValueChange = { viewModel.onAction(RegisterAction.OnConfirmPasswordChanged(it)) },
            placeholder = "Confirm Password",
            leadingIcon = Icons.Default.Lock,
            isPassword = true,
            isPasswordVisible = state.isConfirmPasswordVisible,
            onTogglePasswordVisibility = { viewModel.onAction(RegisterAction.OnToggleConfirmPasswordVisibility) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            error = state.confirmPasswordError?.asString(),
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Register Button
        AuthGradientButton(
            text = "Create Account",
            onClick = { viewModel.onAction(RegisterAction.OnRegisterClicked) },
            isLoading = state.isLoading,
            enabled = !state.isLoading,
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Social Sign-up
        AuthDivider(modifier = Modifier.fillMaxWidth())

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            SocialLoginButton(
                text = "Google",
                icon = AuthIcons.Google,
                onClick = { viewModel.onAction(RegisterAction.OnGoogleSignUpClicked) },
                modifier = Modifier.weight(1f),
            )
            SocialLoginButton(
                text = "Apple",
                icon = AuthIcons.Apple,
                onClick = { viewModel.onAction(RegisterAction.OnAppleSignUpClicked) },
                modifier = Modifier.weight(1f),
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        // Login Prompt
        val loginText = buildAnnotatedString {
            append("Already have an account? ")
            withStyle(
                style = SpanStyle(
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                ),
            ) {
                append("Login")
            }
        }

        Text(
            text = loginText,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier
                .padding(bottom = 32.dp)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                ) { viewModel.onAction(RegisterAction.OnLoginClicked) },
        )
    }
}
