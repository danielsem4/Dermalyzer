package org.dermalyzer.config

data class JwtConfig(
    val secret: String,
    val issuer: String,
    val audience: String,
    val realm: String,
    val accessTokenLifetimeMs: Long = 15 * 60 * 1000L,
    val refreshTokenLifetimeDays: Long = 30,
) {
    companion object {
        fun fromEnvironment(): JwtConfig = JwtConfig(
            secret = System.getenv("JWT_SECRET")
                ?: error("JWT_SECRET environment variable is required"),
            issuer = System.getenv("JWT_ISSUER") ?: "https://dermalyzer.org",
            audience = System.getenv("JWT_AUDIENCE") ?: "https://dermalyzer.org",
            realm = "Dermalyzer",
        )
    }
}
