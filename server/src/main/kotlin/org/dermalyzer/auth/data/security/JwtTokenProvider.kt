package org.dermalyzer.auth.data.security

import com.auth0.jwt.JWT
import com.auth0.jwt.JWTVerifier
import com.auth0.jwt.algorithms.Algorithm
import org.dermalyzer.auth.domain.model.UserRole
import org.dermalyzer.config.JwtConfig
import java.util.*
import kotlin.uuid.Uuid

class JwtTokenProvider(private val config: JwtConfig) {

    fun generateAccessToken(userId: Uuid, role: UserRole): String {
        return JWT.create()
            .withAudience(config.audience)
            .withIssuer(config.issuer)
            .withClaim("userId", userId.toString())
            .withClaim("role", role.name)
            .withExpiresAt(Date(System.currentTimeMillis() + config.accessTokenLifetimeMs))
            .sign(Algorithm.HMAC256(config.secret))
    }

    fun generateRefreshToken(): String = Uuid.random().toString()

    fun buildVerifier(): JWTVerifier {
        return JWT.require(Algorithm.HMAC256(config.secret))
            .withAudience(config.audience)
            .withIssuer(config.issuer)
            .build()
    }
}
