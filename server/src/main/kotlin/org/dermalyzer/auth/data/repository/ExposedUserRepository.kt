@file:Suppress("DEPRECATION")

package org.dermalyzer.auth.data.repository

import org.dermalyzer.auth.data.table.UsersTable
import org.dermalyzer.auth.domain.model.User
import org.dermalyzer.auth.domain.model.UserRole
import org.dermalyzer.auth.domain.repository.UserRepository
import org.jetbrains.exposed.v1.core.ResultRow
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.insert
import org.jetbrains.exposed.v1.jdbc.selectAll
import org.jetbrains.exposed.v1.jdbc.transactions.experimental.newSuspendedTransaction
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneOffset
import kotlin.uuid.Uuid

class ExposedUserRepository : UserRepository {

    override suspend fun findById(id: Uuid): User? = dbQuery {
        UsersTable.selectAll()
            .where { UsersTable.id eq id }
            .map { it.toUser() }
            .singleOrNull()
    }

    override suspend fun findByEmail(email: String): User? = dbQuery {
        UsersTable.selectAll()
            .where { UsersTable.email eq email }
            .map { it.toUser() }
            .singleOrNull()
    }

    override suspend fun create(email: String, hashedPassword: String, phoneNumber: String, role: UserRole): User = dbQuery {
        val now = Instant.now()
        val result = UsersTable.insert {
            it[UsersTable.email] = email
            it[UsersTable.hashedPassword] = hashedPassword
            it[UsersTable.phoneNumber] = phoneNumber
            it[UsersTable.role] = role.name
            it[UsersTable.createdAt] = now
            it[UsersTable.updatedAt] = now
        }
        User(
            id = result[UsersTable.id],
            email = result[UsersTable.email],
            hashedPassword = result[UsersTable.hashedPassword],
            phoneNumber = result[UsersTable.phoneNumber],
            role = UserRole.valueOf(result[UsersTable.role]),
            createdAt = result[UsersTable.createdAt].toLocalDateTime(),
            updatedAt = result[UsersTable.updatedAt].toLocalDateTime(),
        )
    }

    override suspend fun existsByEmail(email: String): Boolean = dbQuery {
        UsersTable.selectAll()
            .where { UsersTable.email eq email }
            .count() > 0
    }

    override suspend fun existsByRole(role: UserRole): Boolean = dbQuery {
        UsersTable.selectAll()
            .where { UsersTable.role eq role.name }
            .count() > 0
    }

    private fun ResultRow.toUser(): User = User(
        id = this[UsersTable.id],
        email = this[UsersTable.email],
        hashedPassword = this[UsersTable.hashedPassword],
        phoneNumber = this[UsersTable.phoneNumber],
        role = UserRole.valueOf(this[UsersTable.role]),
        createdAt = this[UsersTable.createdAt].toLocalDateTime(),
        updatedAt = this[UsersTable.updatedAt].toLocalDateTime(),
    )

    private fun Instant.toLocalDateTime(): LocalDateTime =
        LocalDateTime.ofInstant(this, ZoneOffset.UTC)

    private suspend fun <T> dbQuery(block: suspend () -> T): T =
        newSuspendedTransaction { block() }
}
