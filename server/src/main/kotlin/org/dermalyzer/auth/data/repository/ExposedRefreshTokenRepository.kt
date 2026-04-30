@file:Suppress("DEPRECATION")

package org.dermalyzer.auth.data.repository

import org.dermalyzer.auth.data.table.RefreshTokensTable
import org.dermalyzer.auth.domain.repository.RefreshTokenRecord
import org.dermalyzer.auth.domain.repository.RefreshTokenRepository
import org.jetbrains.exposed.v1.core.ResultRow
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.insert
import org.jetbrains.exposed.v1.jdbc.selectAll
import org.jetbrains.exposed.v1.jdbc.transactions.experimental.newSuspendedTransaction
import org.jetbrains.exposed.v1.jdbc.update
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneOffset
import kotlin.uuid.Uuid

class ExposedRefreshTokenRepository : RefreshTokenRepository {

    override suspend fun store(userId: Uuid, tokenHash: String, expiresAt: LocalDateTime) = dbQuery {
        RefreshTokensTable.insert {
            it[RefreshTokensTable.userId] = userId
            it[RefreshTokensTable.tokenHash] = tokenHash
            it[RefreshTokensTable.expiresAt] = expiresAt.toInstant(ZoneOffset.UTC)
            it[RefreshTokensTable.createdAt] = Instant.now()
            it[RefreshTokensTable.revoked] = false
        }
        Unit
    }

    override suspend fun findByTokenHash(tokenHash: String): RefreshTokenRecord? = dbQuery {
        RefreshTokensTable.selectAll()
            .where { RefreshTokensTable.tokenHash eq tokenHash }
            .map { it.toRecord() }
            .singleOrNull()
    }

    override suspend fun revokeByTokenHash(tokenHash: String): Unit = dbQuery {
        RefreshTokensTable.update({ RefreshTokensTable.tokenHash eq tokenHash }) {
            it[revoked] = true
        }
        Unit
    }

    override suspend fun revokeAllForUser(userId: Uuid): Unit = dbQuery {
        RefreshTokensTable.update({ RefreshTokensTable.userId eq userId }) {
            it[revoked] = true
        }
        Unit
    }

    private fun ResultRow.toRecord(): RefreshTokenRecord = RefreshTokenRecord(
        id = this[RefreshTokensTable.id],
        userId = this[RefreshTokensTable.userId],
        tokenHash = this[RefreshTokensTable.tokenHash],
        expiresAt = LocalDateTime.ofInstant(this[RefreshTokensTable.expiresAt], ZoneOffset.UTC),
        createdAt = LocalDateTime.ofInstant(this[RefreshTokensTable.createdAt], ZoneOffset.UTC),
        revoked = this[RefreshTokensTable.revoked],
    )

    private suspend fun <T> dbQuery(block: suspend () -> T): T =
        newSuspendedTransaction { block() }
}
