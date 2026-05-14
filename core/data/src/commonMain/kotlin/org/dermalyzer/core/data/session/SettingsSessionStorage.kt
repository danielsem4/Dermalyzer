package org.dermalyzer.core.data.session

import com.russhwolf.settings.Settings
import org.dermalyzer.core.domain.session.SessionStorage

class SettingsSessionStorage(private val settings: Settings) : SessionStorage {

    override fun saveToken(token: String) {
        settings.putString(KEY_TOKEN, token)
    }

    override fun getToken(): String? {
        return settings.getStringOrNull(KEY_TOKEN)
    }

    override fun clearToken() {
        settings.remove(KEY_TOKEN)
    }

    companion object {
        private const val KEY_TOKEN = "auth_token"
    }
}
