package org.dermalyzer.config

data class DatabaseConfig(
    val jdbcUrl: String,
    val driverClassName: String,
    val username: String,
    val password: String,
    val maxPoolSize: Int = 10,
) {
    companion object {
        fun fromEnvironment(): DatabaseConfig = DatabaseConfig(
            jdbcUrl = System.getenv("DB_URL") ?: "jdbc:postgresql://localhost:5432/dermalyzer",
            driverClassName = "org.postgresql.Driver",
            username = System.getenv("DB_USER") ?: "postgres",
            password = System.getenv("DB_PASSWORD") ?: "a123456",
            maxPoolSize = System.getenv("DB_MAX_POOL_SIZE")?.toIntOrNull() ?: 10,
        )
    }
}
