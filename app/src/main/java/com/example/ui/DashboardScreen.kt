package com.example.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContactPhone
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.IdentityNoteEntity
import com.example.data.PasswordEntryEntity
import com.example.ui.components.HelpGuideModal
import com.example.ui.components.IdentityNotesModal
import com.example.ui.components.KeyGuardLogoAvatar
import com.example.ui.components.PasswordVaultModal
import com.example.ui.components.ProOutlineBadge
import com.example.ui.components.QuickHubOverlay
import com.example.ui.components.ResetConfirmModal
import com.example.ui.components.SettingsMenuOverlay
import com.example.ui.components.TokenStudioModal
import com.example.ui.components.TotpAuthenticatorModal
import com.example.ui.theme.AmberGold
import com.example.ui.theme.CrimsonRose
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.DeepCodeWell
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateHubCard
import com.example.ui.theme.SlateTileSurface
import com.example.ui.theme.VioletAccent

@Composable
fun KeyGuardDashboardScreen(
    state: KeyGuardUiState,
    viewModel: KeyGuardViewModel,
) {
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.statusMessage) {
        val msg = state.statusMessage
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.consumeStatusMessage()
        }
    }

    BackHandler(enabled = state.activeOverlay != ActiveOverlay.None) {
        when (state.activeOverlay) {
            ActiveOverlay.SettingsMenu -> viewModel.openOverlay(ActiveOverlay.QuickHub)
            else -> viewModel.closeOverlay()
        }
    }

    val copyToClipboard: (String, String) -> Unit = { label, text ->
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        clipboard?.setPrimaryClip(ClipData.newPlainText(label, text))
        viewModel.showMessage("$label copied to clipboard")
    }

    val readClipboardText: () -> String? = {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        clipboard?.primaryClip?.takeIf { it.itemCount > 0 }
            ?.getItemAt(0)
            ?.coerceToText(context)
            ?.toString()
            ?.trim()
    }

    val isLight = state.preferences.lightBackdrop
    val backdropBrush = if (isLight) {
        Brush.verticalGradient(listOf(Color(0xFFF3F6FB), Color(0xFFE9EFF8)))
    } else {
        Brush.verticalGradient(listOf(ObsidianBg, ObsidianSurface, Color(0xFF0A0E16)))
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backdropBrush),
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = {
                SnackbarHost(
                    hostState = snackbarHostState,
                    modifier = Modifier.padding(bottom = 76.dp),
                )
            },
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.TopCenter,
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .widthIn(max = 640.dp)
                        .padding(horizontal = 16.dp),
                ) {
                    DashboardTopHeader(
                        remainingSeconds = state.globalRemainingSeconds,
                        progress = state.globalProgress,
                        isLight = isLight,
                        onOpenHub = { viewModel.openOverlay(ActiveOverlay.QuickHub) },
                    )

                    Spacer(Modifier.height(10.dp))

                    SearchAndFilterBar(
                        searchQuery = state.searchQuery,
                        activeFilter = state.filter,
                        isLight = isLight,
                        onSearchChange = viewModel::updateSearchQuery,
                        onFilterSelect = viewModel::setFilter,
                    )

                    Spacer(Modifier.height(10.dp))

                    val showTotp = state.filter == DashboardFilter.ALL || state.filter == DashboardFilter.TOTP
                    val showPasswords = state.filter == DashboardFilter.ALL || state.filter == DashboardFilter.PASSWORDS
                    val showNotes = state.filter == DashboardFilter.ALL || state.filter == DashboardFilter.NOTES

                    val visibleCount =
                        (if (showTotp) state.totpItems.size else 0) +
                            (if (showPasswords) state.passwordEntries.size else 0) +
                            (if (showNotes) state.identityNotes.size else 0)

                    if (visibleCount == 0) {
                        EmptyVaultView(
                            isFiltered = state.searchQuery.isNotBlank() || state.filter != DashboardFilter.ALL,
                            isLight = isLight,
                            onOpenTotp = { viewModel.openOverlay(ActiveOverlay.TotpModal) },
                            onOpenPassword = { viewModel.openOverlay(ActiveOverlay.PasswordModal) },
                            onOpenHub = { viewModel.openOverlay(ActiveOverlay.QuickHub) },
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth(),
                        )
                    } else {
                        LazyColumn(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                                .testTag("vault_list"),
                            contentPadding = PaddingValues(top = 4.dp, bottom = 96.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            if (showTotp && state.totpItems.isNotEmpty()) {
                                item(key = "hdr_totp") {
                                    SectionHeaderRow(
                                        title = "2FA AUTHENTICATOR (${state.totpItems.size})",
                                        accent = ElectricBlue,
                                        actionLabel = "Add Key",
                                        onAction = { viewModel.openOverlay(ActiveOverlay.TotpModal) },
                                    )
                                }
                                items(
                                    items = state.totpItems,
                                    key = { "totp_${it.entity.id}" },
                                ) { item ->
                                    TotpVaultCard(
                                        item = item,
                                        maskSecret = state.preferences.maskSecrets,
                                        isLight = isLight,
                                        onCopy = { code -> copyToClipboard("2FA OTP", code) },
                                        onDelete = { viewModel.deleteTotpAccount(item.entity.id) },
                                    )
                                }
                            }

                            if (showPasswords && state.passwordEntries.isNotEmpty()) {
                                item(key = "hdr_pwd") {
                                    SectionHeaderRow(
                                        title = "PASSWORD VAULT (${state.passwordEntries.size})",
                                        accent = AmberGold,
                                        actionLabel = "Generate",
                                        onAction = { viewModel.openOverlay(ActiveOverlay.PasswordModal) },
                                    )
                                }
                                items(
                                    items = state.passwordEntries,
                                    key = { "pwd_${it.id}" },
                                ) { entry ->
                                    val isRevealed = !state.preferences.maskSecrets || entry.id in state.revealedPasswordIds
                                    PasswordVaultCard(
                                        entry = entry,
                                        isRevealed = isRevealed,
                                        isLight = isLight,
                                        onToggleReveal = { viewModel.togglePasswordReveal(entry.id) },
                                        onCopy = { copyToClipboard("${entry.serviceName} password", entry.password) },
                                        onDelete = { viewModel.deletePasswordEntry(entry.id) },
                                    )
                                }
                            }

                            if (showNotes && state.identityNotes.isNotEmpty()) {
                                item(key = "hdr_notes") {
                                    SectionHeaderRow(
                                        title = "NAME & CONTACT NOTES (${state.identityNotes.size})",
                                        accent = EmeraldGreen,
                                        actionLabel = "Add Note",
                                        onAction = { viewModel.openOverlay(ActiveOverlay.IdentityModal()) },
                                    )
                                }
                                items(
                                    items = state.identityNotes,
                                    key = { "note_${it.id}" },
                                ) { note ->
                                    IdentityNoteCard(
                                        note = note,
                                        maskValue = state.preferences.maskSecrets,
                                        isLight = isLight,
                                        onCopy = { copyToClipboard(note.label, note.value) },
                                        onDelete = { viewModel.deleteIdentityNote(note.id) },
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Bottom Floating CTA Pill matching the signature red pill in the screenshots
        AnimatedVisibility(
            visible = state.activeOverlay == ActiveOverlay.None,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .navigationBarsPadding()
                .padding(bottom = 12.dp, start = 16.dp, end = 16.dp),
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Button(
                    onClick = { viewModel.openOverlay(ActiveOverlay.TotpModal) },
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("bottom_quick_2fa_pill"),
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CrimsonRose,
                        contentColor = Color.White,
                    ),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                ) {
                    Icon(Icons.Default.Bolt, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "QUICK 2FA LIVE",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                    )
                }

                Surface(
                    onClick = { viewModel.openOverlay(ActiveOverlay.QuickHub) },
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("bottom_hub_pill"),
                    shape = RoundedCornerShape(50),
                    color = SlateHubCard,
                    border = BorderStroke(1.dp, SlateBorder),
                    shadowElevation = 8.dp,
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.Default.GridView,
                            contentDescription = stringResource(R.string.cd_open_hub),
                            tint = ElectricBlue,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = "Tools Hub",
                            color = Color.White,
                            style = MaterialTheme.typography.labelLarge,
                        )
                    }
                }
            }
        }

        // Overlays & Modals
        QuickHubOverlay(
            visible = state.activeOverlay == ActiveOverlay.QuickHub,
            onDismiss = viewModel::closeOverlay,
            onOpenOverlay = viewModel::openOverlay,
            onSyncTimers = {
                viewModel.closeOverlay()
                viewModel.showMessage("2FA timers synchronized")
            },
        )

        SettingsMenuOverlay(
            visible = state.activeOverlay == ActiveOverlay.SettingsMenu,
            preferences = state.preferences,
            onDismiss = viewModel::closeOverlay,
            onBackToHub = { viewModel.openOverlay(ActiveOverlay.QuickHub) },
            onOpenOverlay = viewModel::openOverlay,
            onToggleMaskSecrets = viewModel::setMaskSecrets,
            onToggleLightBackdrop = viewModel::setLightBackdrop,
        )

        TotpAuthenticatorModal(
            visible = state.activeOverlay == ActiveOverlay.TotpModal,
            state = state.totpModal,
            onSecretChange = viewModel::onTotpSecretInputChanged,
            onIssuerChange = viewModel::onTotpIssuerChanged,
            onLabelChange = viewModel::onTotpLabelChanged,
            onPasteKey = {
                val pasted = readClipboardText()
                if (!pasted.isNullOrBlank()) {
                    viewModel.onTotpSecretInputChanged(pasted)
                } else {
                    viewModel.showMessage("Clipboard is empty")
                }
            },
            onCopyOtp = { code -> copyToClipboard("2FA OTP", code) },
            onSaveToVault = viewModel::saveTotpAccount,
            onClear = viewModel::clearTotpInputs,
            onDismiss = viewModel::closeOverlay,
        )

        PasswordVaultModal(
            visible = state.activeOverlay == ActiveOverlay.PasswordModal,
            state = state.passwordModal,
            onServiceChange = { viewModel.updatePasswordFields(service = it) },
            onUsernameChange = { viewModel.updatePasswordFields(username = it) },
            onLengthChange = {
                viewModel.updatePasswordFields(length = it)
                viewModel.regeneratePassword()
            },
            onToggleUpper = {
                viewModel.updatePasswordFields(upper = !state.passwordModal.includeUpper)
                viewModel.regeneratePassword()
            },
            onToggleLower = {
                viewModel.updatePasswordFields(lower = !state.passwordModal.includeLower)
                viewModel.regeneratePassword()
            },
            onToggleDigits = {
                viewModel.updatePasswordFields(digits = !state.passwordModal.includeDigits)
                viewModel.regeneratePassword()
            },
            onToggleSymbols = {
                viewModel.updatePasswordFields(symbols = !state.passwordModal.includeSymbols)
                viewModel.regeneratePassword()
            },
            onRegenerate = viewModel::regeneratePassword,
            onCopy = { pwd -> copyToClipboard("Password", pwd) },
            onSave = viewModel::savePasswordEntry,
            onDismiss = viewModel::closeOverlay,
        )

        TokenStudioModal(
            visible = state.activeOverlay == ActiveOverlay.TokenModal,
            state = state.tokenModal,
            onHashInputChange = viewModel::onHashInputChanged,
            onRegenerateAll = viewModel::regenerateAllTokens,
            onCopy = { value -> copyToClipboard("Token", value) },
            onDismiss = viewModel::closeOverlay,
        )

        IdentityNotesModal(
            visible = state.activeOverlay is ActiveOverlay.IdentityModal,
            state = state.identityModal,
            onCategoryChange = { viewModel.updateIdentityModal(category = it) },
            onLabelChange = { viewModel.updateIdentityModal(label = it) },
            onValueChange = { viewModel.updateIdentityModal(value = it) },
            onSuggestAlias = viewModel::suggestAlias,
            onPasteValue = {
                val pasted = readClipboardText()
                if (!pasted.isNullOrBlank()) {
                    viewModel.updateIdentityModal(value = pasted)
                } else {
                    viewModel.showMessage("Clipboard is empty")
                }
            },
            onSave = viewModel::saveIdentityNote,
            onDismiss = viewModel::closeOverlay,
        )

        HelpGuideModal(
            visible = state.activeOverlay == ActiveOverlay.HelpModal,
            onDismiss = viewModel::closeOverlay,
        )

        ResetConfirmModal(
            visible = state.activeOverlay == ActiveOverlay.ResetConfirmModal,
            onConfirmReset = viewModel::clearAllVaultData,
            onDismiss = viewModel::closeOverlay,
        )
    }
}

@Composable
private fun DashboardTopHeader(
    remainingSeconds: Int,
    progress: Float,
    isLight: Boolean,
    onOpenHub: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        KeyGuardLogoAvatar(size = 40.dp)
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Spacer(Modifier.width(8.dp))
                ProOutlineBadge()
            }
            Text(
                text = "Local Security Vault",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        // Global 30s TOTP cycle countdown ring
        Box(
            modifier = Modifier.size(40.dp),
            contentAlignment = Alignment.Center,
        ) {
            CircularProgressIndicator(
                progress = { progress },
                modifier = Modifier.size(36.dp),
                strokeWidth = 3.dp,
                color = if (remainingSeconds <= 5) CrimsonRose else ElectricBlue,
                trackColor = if (isLight) Color(0xFFD9E2EF) else SlateTileSurface,
            )
            Text(
                text = "${remainingSeconds}s",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = if (remainingSeconds <= 5) CrimsonRose else MaterialTheme.colorScheme.onBackground,
            )
        }

        Spacer(Modifier.width(6.dp))

        // Top-right floating Hub avatar trigger (matching screenshot top-right floating badge)
        IconButton(
            onClick = onOpenHub,
            modifier = Modifier.testTag("top_hub_button"),
        ) {
            Surface(
                modifier = Modifier.size(38.dp),
                shape = CircleShape,
                color = SlateHubCard,
                border = BorderStroke(1.5.dp, ElectricBlue.copy(alpha = 0.8f)),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.GridView,
                        contentDescription = stringResource(R.string.cd_open_hub),
                        tint = ElectricBlue,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun SearchAndFilterBar(
    searchQuery: String,
    activeFilter: DashboardFilter,
    isLight: Boolean,
    onSearchChange: (String) -> Unit,
    onFilterSelect: (DashboardFilter) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchChange,
            placeholder = { Text("Search 2FA keys, passwords, or notes…") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { onSearchChange("") }) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = stringResource(R.string.clear),
                        )
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = if (isLight) Color.White else SlateHubCard.copy(alpha = 0.8f),
                unfocusedContainerColor = if (isLight) Color.White else SlateHubCard.copy(alpha = 0.7f),
                focusedBorderColor = ElectricBlue,
                unfocusedBorderColor = if (isLight) Color(0xFFD5DCE8) else SlateBorder,
            ),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("dashboard_search_input"),
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(DashboardFilter.entries) { filter ->
                val selected = filter == activeFilter
                FilterChip(
                    selected = selected,
                    onClick = { onFilterSelect(filter) },
                    label = { Text(filter.label, fontWeight = FontWeight.SemiBold) },
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("filter_chip_${filter.name.lowercase()}"),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = ElectricBlue.copy(alpha = 0.2f),
                        selectedLabelColor = ElectricBlue,
                        containerColor = if (isLight) Color.White else SlateTileSurface,
                        labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = selected,
                        borderColor = if (isLight) Color(0xFFD5DCE8) else SlateBorder,
                        selectedBorderColor = ElectricBlue,
                    ),
                )
            }
        }
    }
}

@Composable
private fun SectionHeaderRow(
    title: String,
    accent: Color,
    actionLabel: String,
    onAction: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = title,
            color = accent,
            style = MaterialTheme.typography.labelSmall,
        )
        Surface(
            onClick = onAction,
            modifier = Modifier.heightIn(min = 48.dp),
            shape = RoundedCornerShape(50),
            color = Color.Transparent,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 8.dp),
            ) {
                Icon(Icons.Default.Add, contentDescription = null, tint = accent, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text(actionLabel, color = accent, style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}

@Composable
private fun TotpVaultCard(
    item: TotpLiveItem,
    maskSecret: Boolean,
    isLight: Boolean,
    onCopy: (String) -> Unit,
    onDelete: () -> Unit,
) {
    val totp = item.totp
    val cardColor = if (isLight) Color.White else SlateHubCard
    val borderColor = if (isLight) Color(0xFFD8E0EC) else SlateBorder
    val codeText = when {
        totp == null -> "------"
        maskSecret -> "••• •••"
        else -> totp.formattedCode
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable(enabled = totp != null) { totp?.code?.let(onCopy) }
            .testTag("totp_card_${item.entity.id}"),
        shape = RoundedCornerShape(18.dp),
        color = cardColor,
        border = BorderStroke(1.dp, borderColor),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    modifier = Modifier.size(38.dp),
                    shape = RoundedCornerShape(11.dp),
                    color = ElectricBlue.copy(alpha = 0.16f),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Shield,
                            contentDescription = null,
                            tint = ElectricBlue,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.entity.issuer,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = item.entity.accountName,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                if (totp != null) {
                    ProOutlineBadge(
                        text = "${totp.remainingSeconds}s",
                        color = if (totp.remainingSeconds <= 5) CrimsonRose else AmberGold,
                    )
                }
                IconButton(onClick = onDelete) {
                    Icon(
                        imageVector = Icons.Default.DeleteOutline,
                        contentDescription = stringResource(R.string.cd_delete_item),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = if (isLight) Color(0xFFF0F4FA) else DeepCodeWell,
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(
                        text = codeText,
                        fontFamily = JetBrainsMonoFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 26.sp,
                        letterSpacing = 2.5.sp,
                        color = if (isLight) Color(0xFF0F172A) else Color.White,
                    )
                    IconButton(
                        onClick = { totp?.code?.let(onCopy) },
                        enabled = totp != null,
                    ) {
                        Icon(
                            imageVector = Icons.Default.ContentCopy,
                            contentDescription = stringResource(R.string.cd_copy_value),
                            tint = ElectricBlue,
                        )
                    }
                }
            }

            if (totp != null) {
                LinearProgressIndicator(
                    progress = { totp.progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .clip(CircleShape),
                    color = if (totp.remainingSeconds <= 5) CrimsonRose else ElectricBlue,
                    trackColor = if (isLight) Color(0xFFE2E8F0) else SlateTileSurface,
                )
            }
        }
    }
}

@Composable
private fun PasswordVaultCard(
    entry: PasswordEntryEntity,
    isRevealed: Boolean,
    isLight: Boolean,
    onToggleReveal: () -> Unit,
    onCopy: () -> Unit,
    onDelete: () -> Unit,
) {
    val cardColor = if (isLight) Color.White else SlateHubCard
    val borderColor = if (isLight) Color(0xFFD8E0EC) else SlateBorder

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("password_card_${entry.id}"),
        shape = RoundedCornerShape(18.dp),
        color = cardColor,
        border = BorderStroke(1.dp, borderColor),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    modifier = Modifier.size(38.dp),
                    shape = RoundedCornerShape(11.dp),
                    color = AmberGold.copy(alpha = 0.16f),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = null,
                            tint = AmberGold,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = entry.serviceName,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = entry.username,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                IconButton(onClick = onToggleReveal) {
                    Icon(
                        imageVector = if (isRevealed) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                        contentDescription = stringResource(R.string.cd_toggle_visibility),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                IconButton(onClick = onCopy) {
                    Icon(
                        imageVector = Icons.Default.ContentCopy,
                        contentDescription = stringResource(R.string.cd_copy_value),
                        tint = ElectricBlue,
                    )
                }
                IconButton(onClick = onDelete) {
                    Icon(
                        imageVector = Icons.Default.DeleteOutline,
                        contentDescription = stringResource(R.string.cd_delete_item),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = if (isLight) Color(0xFFF0F4FA) else DeepCodeWell,
            ) {
                Text(
                    text = if (isRevealed) entry.password else "•".repeat(entry.password.length.coerceIn(8, 18)),
                    fontFamily = JetBrainsMonoFontFamily,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 14.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                )
            }
        }
    }
}

@Composable
private fun IdentityNoteCard(
    note: IdentityNoteEntity,
    maskValue: Boolean,
    isLight: Boolean,
    onCopy: () -> Unit,
    onDelete: () -> Unit,
) {
    val isContact = note.category == "Contact Note"
    val accent = if (isContact) EmeraldGreen else VioletAccent
    val cardColor = if (isLight) Color.White else SlateHubCard
    val borderColor = if (isLight) Color(0xFFD8E0EC) else SlateBorder

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("identity_card_${note.id}"),
        shape = RoundedCornerShape(18.dp),
        color = cardColor,
        border = BorderStroke(1.dp, borderColor),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Surface(
                modifier = Modifier.size(38.dp),
                shape = RoundedCornerShape(11.dp),
                color = accent.copy(alpha = 0.16f),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = if (isContact) Icons.Default.ContactPhone else Icons.Default.Badge,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = note.label,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = if (maskValue) "••••••••" else note.value,
                    fontFamily = JetBrainsMonoFontFamily,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            IconButton(onClick = onCopy) {
                Icon(
                    imageVector = Icons.Default.ContentCopy,
                    contentDescription = stringResource(R.string.cd_copy_value),
                    tint = ElectricBlue,
                )
            }
            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Default.DeleteOutline,
                    contentDescription = stringResource(R.string.cd_delete_item),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun EmptyVaultView(
    isFiltered: Boolean,
    isLight: Boolean,
    onOpenTotp: () -> Unit,
    onOpenPassword: () -> Unit,
    onOpenHub: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.padding(bottom = 72.dp),
        contentAlignment = Alignment.Center,
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = if (isLight) Color.White else SlateHubCard,
            border = BorderStroke(1.dp, if (isLight) Color(0xFFD8E0EC) else SlateBorder),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                KeyGuardLogoAvatar(size = 56.dp)
                Text(
                    text = if (isFiltered) "No matching items" else "Your KeyGuard Vault is ready",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = if (isFiltered) {
                        "Try clearing your search or switching category tabs."
                    } else {
                        "Add a 2FA Base32 key for live TOTP codes, generate strong passwords, or open the Tools Hub."
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(Modifier.height(4.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Button(
                        onClick = onOpenTotp,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("empty_add_2fa_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ElectricBlue,
                            contentColor = Color.White,
                        ),
                    ) {
                        Icon(Icons.Default.Key, contentDescription = null, modifier = Modifier.size(17.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Add 2FA", maxLines = 1)
                    }
                    OutlinedButton(
                        onClick = onOpenPassword,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("empty_gen_pwd_button"),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, SlateBorder),
                    ) {
                        Icon(Icons.Default.Lock, contentDescription = null, modifier = Modifier.size(17.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Password", maxLines = 1)
                    }
                }
                OutlinedButton(
                    onClick = onOpenHub,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("empty_open_hub_button"),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, AmberGold.copy(alpha = 0.6f)),
                ) {
                    Icon(Icons.Default.GridView, contentDescription = null, tint = AmberGold, modifier = Modifier.size(17.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Open Quick Tools Hub", color = AmberGold)
                }
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0D111A)
@Composable
private fun EmptyVaultPreview() {
    com.example.ui.theme.KeyGuardTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(ObsidianBg)
                .padding(16.dp),
        ) {
            EmptyVaultView(
                isFiltered = false,
                isLight = false,
                onOpenTotp = {},
                onOpenPassword = {},
                onOpenHub = {},
                modifier = Modifier.fillMaxSize(),
            )
        }
    }
}
