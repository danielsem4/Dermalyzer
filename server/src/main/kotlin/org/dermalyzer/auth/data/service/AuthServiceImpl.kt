package org.dermalyzer.auth.data.service

import org.dermalyzer.auth.data.security.JwtTokenProvider
import org.dermalyzer.auth.data.security.PasswordHasher
import org.dermalyzer.auth.domain.model.AuthTokens
import org.dermalyzer.auth.domain.model.UserRole
import org.dermalyzer.auth.domain.repository.RefreshTokenRepository
import org.dermalyzer.auth.domain.repository.UserRepository
import org.dermalyzer.auth.domain.service.*
import org.dermalyzer.config.JwtConfig
import java.security.MessageDigest
import java.time.LocalDateTime
import kotlin.uuid.Uuid

class AuthServiceImpl(
    private val userRepository: UserRepository,
    private val refreshTokenRepository: RefreshTokenRepository,
    private val passwordHasher: PasswordHasher,
    private val jwtTokenProvider: JwtTokenProvider,
    private val jwtConfig: JwtConfig,
) : AuthService {

    override suspend fun register(email: String, password: String, phoneNumber: String): AuthResult<AuthTokens> {
        if (userRepository.existsByEmail(email)) {
            return AuthResult.Failure(AuthError.EmailAlreadyExists)
        }

        val hashedPassword = passwordHasher.hash(password)
        val user = userRepository.create(email, hashedPassword, phoneNumber, UserRole.SUBSCRIBER)

        return AuthResult.Success(generateTokenPair(user.id, user.role))
    }

    override suspend fun login(email: String, password: String): AuthResult<AuthTokens> {
        val user = userRepository.findByEmail(email)
            ?: return AuthResult.Failure(AuthError.InvalidCredentials)

        if (!passwordHasher.verify(password, user.hashedPassword)) {
            return AuthResult.Failure(AuthError.InvalidCredentials)
        }

        return AuthResult.Success(generateTokenPair(user.id, user.role))
    }

    override suspend fun refresh(refreshToken: String): AuthResult<AuthTokens> {
        val tokenHash = hashToken(refreshToken)
        val record = refreshTokenRepository.findByTokenHash(tokenHash)
            ?: return AuthResult.Failure(AuthError.InvalidRefreshToken)

        if (record.revoked || record.expiresAt.isBefore(LocalDateTime.now())) {
            return AuthResult.Failure(AuthError.InvalidRefreshToken)
        }

        refreshTokenRepository.revokeByTokenHash(tokenHash)

        val user = userRepository.findById(record.userId)
            ?: return AuthResult.Failure(AuthError.UserNotFound)

        return AuthResult.Success(generateTokenPair(user.id, user.role))
    }

    override suspend fun me(userId: Uuid): AuthResult<UserResponse> {
        val user = userRepository.findById(userId)
            ?: return AuthResult.Failure(AuthError.UserNotFound)

        return AuthResult.Success(
            UserResponse(
                id = user.id.toString(),
                email = user.email,
                role = user.role.name,
                createdAt = user.createdAt.toString(),
            )
        )
    }

    override suspend fun logout(refreshToken: String) {
        val tokenHash = hashToken(refreshToken)
        refreshTokenRepository.revokeByTokenHash(tokenHash)
    }

    private suspend fun generateTokenPair(userId: Uuid, role: UserRole): AuthTokens {
        val accessToken = jwtTokenProvider.generateAccessToken(userId, role)
        val refreshToken = jwtTokenProvider.generateRefreshToken()
        val tokenHash = hashToken(refreshToken)
        val expiresAt = LocalDateTime.now().plusDays(jwtConfig.refreshTokenLifetimeDays)

        refreshTokenRepository.store(userId, tokenHash, expiresAt)

        return AuthTokens(accessToken, refreshToken)
    }

    private fun hashToken(token: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        return digest.digest(token.toByteArray())
            .joinToString("") { "%02x".format(it) }
    }
}
