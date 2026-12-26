package com.example.ui

import com.example.crypto.PasswordStrength
import com.example.crypto.TotpResult
import com.example.data.IdentityNoteEntity
import com.example.data.KeyGuardPreferences
import com.example.data.PasswordEntryEntity
import com.example.data.TotpAccountEntity

enum class DashboardFilter(val label: String) {
    ALL("All"),
    TOTP("2FA Codes"),
    PASSWORDS("Passwords"),
    NOTES("Notes"),
}

sealed interface ActiveOverlay {
    data object None : ActiveOverlay
    data object QuickHub : ActiveOverlay
    data object SettingsMenu : ActiveOverlay
    data object TotpModal : ActiveOverlay
    data object PasswordModal : ActiveOverlay
    data object TokenModal : ActiveOverlay
    data class IdentityModal(val defaultCategory: String = "Name & Alias") : ActiveOverlay
    data object HelpModal : ActiveOverlay
    data object ResetConfirmModal : ActiveOverlay
}

data class TotpLiveItem(
    val entity: TotpAccountEntity,
    val totp: TotpResult?,
)

data class TotpModalState(
    val secretInput: String = "",
    val labelInput: String = "",
    val issuerInput: String = "",
    val liveResult: TotpResult? = null,
    val isInvalidInput: Boolean = false,
)

data class PasswordModalState(
    val serviceInput: String = "",
    val usernameInput: String = "",
    val generatedPassword: String = "",
    val length: Int = 16,
    val includeUpper: Boolean = true,
    val includeLower: Boolean = true,
    val includeDigits: Boolean = true,
    val includeSymbols: Boolean = true,
    val strength: PasswordStrength = PasswordStrength.STRONG,
)

data class TokenModalState(
    val uuidValue: String = "",
    val hexTokenValue: String = "",
    val base32KeyValue: String = "",
    val hashInput: String = "",
    val sha256Output: String = "",
)

data class IdentityModalState(
    val category: String = "Name & Alias",
    val labelInput: String = "",
    val valueInput: String = "",
)

data class KeyGuardUiState(
    val activeOverlay: ActiveOverlay = ActiveOverlay.None,
    val filter: DashboardFilter = DashboardFilter.ALL,
    val searchQuery: String = "",
    val totpItems: List<TotpLiveItem> = emptyList(),
    val passwordEntries: List<PasswordEntryEntity> = emptyList(),
    val identityNotes: List<IdentityNoteEntity> = emptyList(),
    val revealedPasswordIds: Set<Int> = emptySet(),
    val preferences: KeyGuardPreferences = KeyGuardPreferences(),
    val globalRemainingSeconds: Int = 30,
    val globalProgress: Float = 1f,
    val totpModal: TotpModalState = TotpModalState(),
    val passwordModal: PasswordModalState = PasswordModalState(),
    val tokenModal: TokenModalState = TokenModalState(),
    val identityModal: IdentityModalState = IdentityModalState(),
    val statusMessage: String? = null,
)
