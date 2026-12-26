package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.crypto.SecurityGenerators
import com.example.crypto.TotpEngine
import com.example.data.IdentityNoteEntity
import com.example.data.KeyGuardPreferences
import com.example.data.PasswordEntryEntity
import com.example.data.TotpAccountEntity
import com.example.data.VaultRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class KeyGuardViewModel(
    private val repository: VaultRepository,
) : ViewModel() {

    private val tickerFlow = flow {
        while (true) {
            emit(System.currentTimeMillis())
            delay(1000L)
        }
    }

    private val localState = MutableStateFlow(LocalUiControls())

    init {
        regeneratePassword()
        regenerateAllTokens()
    }

    val uiState: StateFlow<KeyGuardUiState> = combine(
        repository.totpAccounts.onStart { emit(emptyList()) },
        repository.passwordEntries.onStart { emit(emptyList()) },
        repository.identityNotes.onStart { emit(emptyList()) },
        repository.preferences.onStart { emit(KeyGuardPreferences()) },
        tickerFlow,
        localState,
    ) { values ->
        @Suppress("UNCHECKED_CAST")
        val totpAccounts = values[0] as List<TotpAccountEntity>
        @Suppress("UNCHECKED_CAST")
        val passwords = values[1] as List<PasswordEntryEntity>
        @Suppress("UNCHECKED_CAST")
        val notes = values[2] as List<IdentityNoteEntity>
        val prefs = values[3] as KeyGuardPreferences
        val nowMillis = values[4] as Long
        val controls = values[5] as LocalUiControls

        val epochSec = nowMillis / 1000L
        val elapsed = (epochSec % 30L).toInt()
        val remaining = (30 - elapsed)
        val progress = remaining.toFloat() / 30f

        val query = controls.searchQuery.trim().lowercase()

        val liveTotpItems = totpAccounts
            .filter {
                query.isEmpty() ||
                    it.issuer.lowercase().contains(query) ||
                    it.accountName.lowercase().contains(query)
            }
            .map { entity ->
                TotpLiveItem(
                    entity = entity,
                    totp = TotpEngine.generateTotp(entity.secretBase32, nowMillis),
                )
            }

        val filteredPasswords = passwords.filter {
            query.isEmpty() ||
                it.serviceName.lowercase().contains(query) ||
                it.username.lowercase().contains(query)
        }

        val filteredNotes = notes.filter {
            query.isEmpty() ||
                it.label.lowercase().contains(query) ||
                it.value.lowercase().contains(query) ||
                it.category.lowercase().contains(query)
        }

        val parsedQuickTotp = TotpEngine.parseInput(controls.totpModal.secretInput)
        val cleanSecret = parsedQuickTotp.secret
        val quickTotpResult = if (cleanSecret.isNotEmpty() && TotpEngine.isValidBase32(cleanSecret)) {
            TotpEngine.generateTotp(cleanSecret, nowMillis)
        } else {
            null
        }
        val isInvalid = cleanSecret.isNotEmpty() && quickTotpResult == null

        KeyGuardUiState(
            activeOverlay = controls.activeOverlay,
            filter = controls.filter,
            searchQuery = controls.searchQuery,
            totpItems = liveTotpItems,
            passwordEntries = filteredPasswords,
            identityNotes = filteredNotes,
            revealedPasswordIds = controls.revealedPasswordIds,
            preferences = prefs,
            globalRemainingSeconds = remaining,
            globalProgress = progress,
            totpModal = controls.totpModal.copy(
                liveResult = quickTotpResult,
                isInvalidInput = isInvalid,
            ),
            passwordModal = controls.passwordModal,
            tokenModal = controls.tokenModal,
            identityModal = controls.identityModal,
            statusMessage = controls.statusMessage,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = KeyGuardUiState(),
    )

    fun openOverlay(overlay: ActiveOverlay) {
        localState.update { state ->
            val updatedIdentity = if (overlay is ActiveOverlay.IdentityModal) {
                state.identityModal.copy(category = overlay.defaultCategory)
            } else {
                state.identityModal
            }
            state.copy(
                activeOverlay = overlay,
                identityModal = updatedIdentity,
            )
        }
    }

    fun closeOverlay() {
        localState.update { it.copy(activeOverlay = ActiveOverlay.None) }
    }

    fun setFilter(filter: DashboardFilter) {
        localState.update { it.copy(filter = filter) }
    }

    fun updateSearchQuery(query: String) {
        localState.update { it.copy(searchQuery = query) }
    }

    fun togglePasswordReveal(id: Int) {
        localState.update { state ->
            val next = if (id in state.revealedPasswordIds) {
                state.revealedPasswordIds - id
            } else {
                state.revealedPasswordIds + id
            }
            state.copy(revealedPasswordIds = next)
        }
    }

    fun onTotpSecretInputChanged(input: String) {
        val parsed = TotpEngine.parseInput(input)
        localState.update { state ->
            state.copy(
                totpModal = state.totpModal.copy(
                    secretInput = input,
                    issuerInput = if (state.totpModal.issuerInput.isBlank() && !parsed.issuer.isNullOrBlank()) {
                        parsed.issuer
                    } else {
                        state.totpModal.issuerInput
                    },
                    labelInput = if (state.totpModal.labelInput.isBlank() && !parsed.label.isNullOrBlank()) {
                        parsed.label
                    } else {
                        state.totpModal.labelInput
                    },
                )
            )
        }
    }

    fun onTotpLabelChanged(label: String) {
        localState.update { it.copy(totpModal = it.totpModal.copy(labelInput = label)) }
    }

    fun onTotpIssuerChanged(issuer: String) {
        localState.update { it.copy(totpModal = it.totpModal.copy(issuerInput = issuer)) }
    }

    fun clearTotpInputs() {
        localState.update { it.copy(totpModal = TotpModalState()) }
    }

    fun saveTotpAccount() {
        val modal = localState.value.totpModal
        val parsed = TotpEngine.parseInput(modal.secretInput)
        val cleanSecret = parsed.secret
        if (!TotpEngine.isValidBase32(cleanSecret)) {
            showMessage("Please enter a valid Base32 secret key (at least 8 characters).")
            return
        }
        viewModelScope.launch {
            repository.saveTotpAccount(
                issuer = modal.issuerInput.trim().ifBlank { parsed.issuer ?: "2FA Key" },
                accountName = modal.labelInput.trim().ifBlank { parsed.label ?: "Personal Account" },
                secretBase32 = cleanSecret,
            )
            localState.update {
                it.copy(
                    totpModal = TotpModalState(),
                    activeOverlay = ActiveOverlay.None,
                    statusMessage = "2FA key saved to local vault",
                )
            }
        }
    }

    fun deleteTotpAccount(id: Int) {
        viewModelScope.launch {
            repository.deleteTotpAccount(id)
            showMessage("2FA key removed")
        }
    }

    fun updatePasswordFields(
        service: String? = null,
        username: String? = null,
        generatedPassword: String? = null,
        length: Int? = null,
        upper: Boolean? = null,
        lower: Boolean? = null,
        digits: Boolean? = null,
        symbols: Boolean? = null,
    ) {
        localState.update { state ->
            val current = state.passwordModal
            val nextLength = (length ?: current.length).coerceIn(8, 32)
            val nextUpper = upper ?: current.includeUpper
            val nextLower = lower ?: current.includeLower
            val nextDigits = digits ?: current.includeDigits
            val nextSymbols = symbols ?: current.includeSymbols
            val nextPassword = generatedPassword ?: current.generatedPassword
            state.copy(
                passwordModal = current.copy(
                    serviceInput = service ?: current.serviceInput,
                    usernameInput = username ?: current.usernameInput,
                    generatedPassword = nextPassword,
                    length = nextLength,
                    includeUpper = nextUpper,
                    includeLower = nextLower,
                    includeDigits = nextDigits,
                    includeSymbols = nextSymbols,
                    strength = SecurityGenerators.evaluateStrength(nextPassword),
                )
            )
        }
    }

    fun regeneratePassword() {
        localState.update { state ->
            val m = state.passwordModal
            val pwd = SecurityGenerators.generatePassword(
                length = m.length,
                useUpper = m.includeUpper,
                useLower = m.includeLower,
                useDigits = m.includeDigits,
                useSymbols = m.includeSymbols,
            )
            state.copy(
                passwordModal = m.copy(
                    generatedPassword = pwd,
                    strength = SecurityGenerators.evaluateStrength(pwd),
                )
            )
        }
    }

    fun savePasswordEntry() {
        val modal = localState.value.passwordModal
        if (modal.generatedPassword.isBlank()) {
            showMessage("Generate or enter a password first")
            return
        }
        viewModelScope.launch {
            repository.savePasswordEntry(
                serviceName = modal.serviceInput.trim(),
                username = modal.usernameInput.trim(),
                password = modal.generatedPassword,
            )
            localState.update {
                it.copy(
                    passwordModal = it.passwordModal.copy(serviceInput = "", usernameInput = ""),
                    activeOverlay = ActiveOverlay.None,
                    statusMessage = "Password saved to local vault",
                )
            }
        }
    }

    fun deletePasswordEntry(id: Int) {
        viewModelScope.launch {
            repository.deletePasswordEntry(id)
            showMessage("Password entry removed")
        }
    }

    fun regenerateAllTokens() {
        localState.update { state ->
            val hashInput = state.tokenModal.hashInput
            state.copy(
                tokenModal = state.tokenModal.copy(
                    uuidValue = SecurityGenerators.generateUuid(),
                    hexTokenValue = SecurityGenerators.generateHexToken(24),
                    base32KeyValue = TotpEngine.generateRandomBase32Secret(16),
                    sha256Output = if (hashInput.isNotEmpty()) SecurityGenerators.sha256Hex(hashInput) else "",
                )
            )
        }
    }

    fun onHashInputChanged(input: String) {
        localState.update { state ->
            state.copy(
                tokenModal = state.tokenModal.copy(
                    hashInput = input,
                    sha256Output = if (input.isNotEmpty()) SecurityGenerators.sha256Hex(input) else "",
                )
            )
        }
    }

    fun updateIdentityModal(category: String? = null, label: String? = null, value: String? = null) {
        localState.update { state ->
            val m = state.identityModal
            state.copy(
                identityModal = m.copy(
                    category = category ?: m.category,
                    labelInput = label ?: m.labelInput,
                    valueInput = value ?: m.valueInput,
                )
            )
        }
    }

    fun suggestAlias() {
        val prefixes = listOf("Nova", "Cipher", "Atlas", "Velo", "Lumen", "Kite", "Echo", "Orion")
        val suffixes = listOf("Vault", "Pulse", "Node", "Peak", "Core", "Wave", "Arc", "Grid")
        val tag = (100..999).random()
        val alias = "${prefixes.random()}${suffixes.random()}_$tag"
        localState.update { state ->
            state.copy(
                identityModal = state.identityModal.copy(
                    category = "Name & Alias",
                    labelInput = state.identityModal.labelInput.ifBlank { "Suggested Handle" },
                    valueInput = alias,
                )
            )
        }
    }

    fun saveIdentityNote() {
        val modal = localState.value.identityModal
        if (modal.valueInput.isBlank()) {
            showMessage("Enter a value before saving")
            return
        }
        viewModelScope.launch {
            repository.saveIdentityNote(
                category = modal.category,
                label = modal.labelInput.trim(),
                value = modal.valueInput.trim(),
            )
            localState.update {
                it.copy(
                    identityModal = IdentityModalState(category = modal.category),
                    activeOverlay = ActiveOverlay.None,
                    statusMessage = "Note saved to local vault",
                )
            }
        }
    }

    fun deleteIdentityNote(id: Int) {
        viewModelScope.launch {
            repository.deleteIdentityNote(id)
            showMessage("Note removed")
        }
    }

    fun setMaskSecrets(enabled: Boolean) {
        viewModelScope.launch { repository.setMaskSecrets(enabled) }
    }

    fun setLightBackdrop(enabled: Boolean) {
        viewModelScope.launch { repository.setLightBackdrop(enabled) }
    }

    fun clearAllVaultData() {
        viewModelScope.launch {
            repository.clearAllData()
            localState.update {
                LocalUiControls(
                    statusMessage = "All local vault data cleared & reset",
                )
            }
            regeneratePassword()
            regenerateAllTokens()
        }
    }

    fun showMessage(message: String) {
        localState.update { it.copy(statusMessage = message) }
    }

    fun consumeStatusMessage() {
        localState.update { it.copy(statusMessage = null) }
    }

    private data class LocalUiControls(
        val activeOverlay: ActiveOverlay = ActiveOverlay.None,
        val filter: DashboardFilter = DashboardFilter.ALL,
        val searchQuery: String = "",
        val revealedPasswordIds: Set<Int> = emptySet(),
        val totpModal: TotpModalState = TotpModalState(),
        val passwordModal: PasswordModalState = PasswordModalState(),
        val tokenModal: TokenModalState = TokenModalState(),
        val identityModal: IdentityModalState = IdentityModalState(),
        val statusMessage: String? = null,
    )

    class Factory(private val repository: VaultRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return KeyGuardViewModel(repository) as T
        }
    }
}
