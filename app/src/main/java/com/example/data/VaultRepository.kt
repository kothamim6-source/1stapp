package com.example.data

import kotlinx.coroutines.flow.Flow

class VaultRepository(
    private val vaultDao: VaultDao,
    private val preferencesRepository: PreferencesRepository,
) {
    val totpAccounts: Flow<List<TotpAccountEntity>> = vaultDao.observeTotpAccounts()
    val passwordEntries: Flow<List<PasswordEntryEntity>> = vaultDao.observePasswordEntries()
    val identityNotes: Flow<List<IdentityNoteEntity>> = vaultDao.observeIdentityNotes()
    val preferences: Flow<KeyGuardPreferences> = preferencesRepository.preferencesFlow

    suspend fun saveTotpAccount(issuer: String, accountName: String, secretBase32: String) {
        vaultDao.insertTotpAccount(
            TotpAccountEntity(
                issuer = issuer.ifBlank { "Authenticator" },
                accountName = accountName.ifBlank { "Personal Key" },
                secretBase32 = secretBase32,
            )
        )
    }

    suspend fun deleteTotpAccount(id: Int) = vaultDao.deleteTotpAccount(id)

    suspend fun savePasswordEntry(serviceName: String, username: String, password: String) {
        vaultDao.insertPasswordEntry(
            PasswordEntryEntity(
                serviceName = serviceName.ifBlank { "Saved Account" },
                username = username.ifBlank { "No username" },
                password = password,
            )
        )
    }

    suspend fun deletePasswordEntry(id: Int) = vaultDao.deletePasswordEntry(id)

    suspend fun saveIdentityNote(category: String, label: String, value: String) {
        vaultDao.insertIdentityNote(
            IdentityNoteEntity(
                category = category,
                label = label.ifBlank { category },
                value = value,
            )
        )
    }

    suspend fun deleteIdentityNote(id: Int) = vaultDao.deleteIdentityNote(id)

    suspend fun setMaskSecrets(enabled: Boolean) = preferencesRepository.setMaskSecrets(enabled)

    suspend fun setLightBackdrop(enabled: Boolean) = preferencesRepository.setLightBackdrop(enabled)

    suspend fun clearAllData() {
        vaultDao.clearAllTotpAccounts()
        vaultDao.clearAllPasswordEntries()
        vaultDao.clearAllIdentityNotes()
        preferencesRepository.clearAll()
    }
}
