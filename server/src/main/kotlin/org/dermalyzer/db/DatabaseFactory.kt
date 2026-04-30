package org.dermalyzer.db

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import org.dermalyzer.auth.data.table.RefreshTokensTable
import org.dermalyzer.auth.data.table.UsersTable
import org.dermalyzer.config.DatabaseConfig
import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.jdbc.SchemaUtils
import org.jetbrains.exposed.v1.jdbc.transactions.transaction

class DatabaseFactory(private val config: DatabaseConfig) {

    fun init() {
        val dataSource = createHikariDataSource()
        Database.connect(dataSource)

        transaction {
            SchemaUtils.create(UsersTable, RefreshTokensTable)
        }
    }

    private fun createHikariDataSource(): HikariDataSource {
        val hikariConfig = HikariConfig().apply {
            driverClassName = config.driverClassName
            jdbcUrl = config.jdbcUrl
            username = config.username
            password = config.password
            maximumPoolSize = config.maxPoolSize
            isAutoCommit = false
            transactionIsolation = "TRANSACTION_REPEATABLE_READ"
            validate()
        }
        return HikariDataSource(hikariConfig)
    }
}
