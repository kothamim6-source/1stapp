package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.keyGuardDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "keyguard_preferences"
)

data class KeyGuardPreferences(
    val maskSecrets: Boolean = false,
    val lightBackdrop: Boolean = false,
)

class PreferencesRepository(private val context: Context) {
    private object Keys {
        val MASK_SECRETS = booleanPreferencesKey("mask_secrets")
        val LIGHT_BACKDROP = booleanPreferencesKey("light_backdrop")
    }

    val preferencesFlow: Flow<KeyGuardPreferences> = context.keyGuardDataStore.data.map { prefs ->
        KeyGuardPreferences(
            maskSecrets = prefs[Keys.MASK_SECRETS] ?: false,
            lightBackdrop = prefs[Keys.LIGHT_BACKDROP] ?: false,
        )
    }

    suspend fun setMaskSecrets(enabled: Boolean) {
        context.keyGuardDataStore.edit { it[Keys.MASK_SECRETS] = enabled }
    }

    suspend fun setLightBackdrop(enabled: Boolean) {
        context.keyGuardDataStore.edit { it[Keys.LIGHT_BACKDROP] = enabled }
    }

    suspend fun clearAll() {
        context.keyGuardDataStore.edit { it.clear() }
    }
}
