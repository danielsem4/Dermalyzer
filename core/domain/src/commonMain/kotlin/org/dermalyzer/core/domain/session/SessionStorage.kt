package org.dermalyzer.core.domain.session

interface SessionStorage {
    fun saveToken(token: String)
    fun getToken(): String?
    fun clearToken()
}
