package org.dermalyzer.auth.routes

import io.ktor.http.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.Serializable
import org.dermalyzer.auth.domain.model.UserRole
import org.dermalyzer.auth.domain.service.AuthError
import org.dermalyzer.auth.domain.service.AuthResult
import org.dermalyzer.auth.domain.service.AuthService
import org.dermalyzer.plugins.ErrorResponse
import org.koin.ktor.ext.inject
import kotlin.uuid.Uuid

@Serializable
data class RegisterRequest(val email: String, val password: String, val phoneNumber: String)

@Serializable
data class LoginRequest(val email: String, val password: String)

@Serializable
data class RefreshRequest(val refreshToken: String)

@Serializable
data class LogoutRequest(val refreshToken: String)

@Serializable
data class TokenResponse(val accessToken: String, val refreshToken: String)

@Serializable
data class UserInfoResponse(val id: String, val email: String, val role: String, val createdAt: String)

fun Route.authRoutes() {
    val authService by inject<AuthService>()

    route("/auth") {
        post("/register") {
            val request = call.receive<RegisterRequest>()

            require(request.email.isNotBlank()) { "Email is required" }
            require(request.password.length >= 6) { "Password must be at least 6 characters" }
            require(request.phoneNumber.isNotBlank()) { "Phone number is required" }

            when (val result = authService.register(request.email.trim(), request.password, request.phoneNumber.trim())) {
                is AuthResult.Success -> call.respond(
                    HttpStatusCode.Created,
                    TokenResponse(result.data.accessToken, result.data.refreshToken)
                )
                is AuthResult.Failure -> call.respond(
                    result.error.toStatusCode(),
                    ErrorResponse(result.error.toMessage())
                )
            }
        }

        post("/login") {
            val request = call.receive<LoginRequest>()

            when (val result = authService.login(request.email.trim(), request.password)) {
                is AuthResult.Success -> call.respond(
                    HttpStatusCode.OK,
                    TokenResponse(result.data.accessToken, result.data.refreshToken)
                )
                is AuthResult.Failure -> call.respond(
                    result.error.toStatusCode(),
                    ErrorResponse(result.error.toMessage())
                )
            }
        }

        post("/refresh") {
            val request = call.receive<RefreshRequest>()

            when (val result = authService.refresh(request.refreshToken)) {
                is AuthResult.Success -> call.respond(
                    HttpStatusCode.OK,
                    TokenResponse(result.data.accessToken, result.data.refreshToken)
                )
                is AuthResult.Failure -> call.respond(
                    result.error.toStatusCode(),
                    ErrorResponse(result.error.toMessage())
                )
            }
        }

        authenticate("auth-jwt") {
            authorize(UserRole.ADMIN, UserRole.SUBSCRIBER) {
                get("/me") {
                    val principal = call.principal<JWTPrincipal>()!!
                    val userId = Uuid.parse(principal.payload.getClaim("userId").asString())

                    when (val result = authService.me(userId)) {
                        is AuthResult.Success -> call.respond(
                            HttpStatusCode.OK,
                            UserInfoResponse(
                                result.data.id,
                                result.data.email,
                                result.data.role,
                                result.data.createdAt,
                            )
                        )
                        is AuthResult.Failure -> call.respond(
                            result.error.toStatusCode(),
                            ErrorResponse(result.error.toMessage())
                        )
                    }
                }

                post("/logout") {
                    val request = call.receive<LogoutRequest>()
                    authService.logout(request.refreshToken)
                    call.respond(HttpStatusCode.NoContent)
                }
            }
        }
    }
}

private fun AuthError.toStatusCode(): HttpStatusCode = when (this) {
    AuthError.EmailAlreadyExists -> HttpStatusCode.Conflict
    AuthError.InvalidCredentials -> HttpStatusCode.Unauthorized
    AuthError.InvalidRefreshToken -> HttpStatusCode.Unauthorized
    AuthError.UserNotFound -> HttpStatusCode.NotFound
}

private fun AuthError.toMessage(): String = when (this) {
    AuthError.EmailAlreadyExists -> "Email already registered"
    AuthError.InvalidCredentials -> "Invalid email or password"
    AuthError.InvalidRefreshToken -> "Invalid or expired refresh token"
    AuthError.UserNotFound -> "User not found"
}
