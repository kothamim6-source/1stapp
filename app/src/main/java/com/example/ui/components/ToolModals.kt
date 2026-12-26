package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.ContentPaste
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.crypto.PasswordStrength
import com.example.ui.IdentityModalState
import com.example.ui.PasswordModalState
import com.example.ui.TokenModalState
import com.example.ui.TotpModalState
import com.example.ui.theme.AmberGold
import com.example.ui.theme.AmberGoldSubtle
import com.example.ui.theme.CrimsonBorder
import com.example.ui.theme.CrimsonRose
import com.example.ui.theme.CrimsonSurface
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.DeepCodeWell
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateModalCard
import com.example.ui.theme.SlateTileSurface
import com.example.ui.theme.TextLightMuted
import com.example.ui.theme.TextLightPrimary
import com.example.ui.theme.TextLightSecondary
import com.example.ui.theme.VioletAccent

@Composable
fun KeyGuardModalShell(
    visible: Boolean,
    title: String,
    subtitle: String,
    badgeText: String,
    badgeColor: Color,
    headerIcon: ImageVector,
    headerIconBg: Color,
    testTag: String,
    onDismiss: () -> Unit,
    content: @Composable ColumnScope.() -> Unit,
) {
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn() + scaleIn(initialScale = 0.94f),
        exit = fadeOut() + scaleOut(targetScale = 0.94f),
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.65f))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onDismiss,
                    ),
            )
            Surface(
                modifier = Modifier
                    .padding(horizontal = 16.dp, vertical = 24.dp)
                    .fillMaxWidth()
                    .widthIn(max = 500.dp)
                    .heightIn(max = 680.dp)
                    .testTag(testTag),
                shape = RoundedCornerShape(24.dp),
                color = SlateModalCard,
                border = BorderStroke(1.dp, SlateBorder),
                shadowElevation = 24.dp,
            ) {
                Column(
                    modifier = Modifier
                        .padding(18.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Surface(
                            modifier = Modifier.size(40.dp),
                            shape = RoundedCornerShape(12.dp),
                            color = headerIconBg,
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = headerIcon,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(21.dp),
                                )
                            }
                        }
                        Spacer(Modifier.width(12.dp))
                        Text(
                            text = title,
                            color = TextLightPrimary,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Spacer(Modifier.width(8.dp))
                        ProOutlineBadge(text = badgeText, color = badgeColor)
                    }

                    Text(
                        text = subtitle,
                        color = TextLightSecondary,
                        style = MaterialTheme.typography.bodyMedium,
                    )

                    content()
                }
            }
        }
    }
}

@Composable
private fun darkModalFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedContainerColor = SlateTileSurface,
    unfocusedContainerColor = SlateTileSurface,
    focusedBorderColor = ElectricBlue,
    unfocusedBorderColor = SlateBorder,
    focusedTextColor = TextLightPrimary,
    unfocusedTextColor = TextLightPrimary,
    focusedPlaceholderColor = TextLightMuted,
    unfocusedPlaceholderColor = TextLightMuted,
    cursorColor = ElectricBlue,
)

@Composable
fun TotpAuthenticatorModal(
    visible: Boolean,
    state: TotpModalState,
    onSecretChange: (String) -> Unit,
    onIssuerChange: (String) -> Unit,
    onLabelChange: (String) -> Unit,
    onPasteKey: () -> Unit,
    onCopyOtp: (String) -> Unit,
    onSaveToVault: () -> Unit,
    onClear: () -> Unit,
    onDismiss: () -> Unit,
) {
    KeyGuardModalShell(
        visible = visible,
        title = stringResource(R.string.totp_title),
        subtitle = stringResource(R.string.totp_subtitle),
        badgeText = stringResource(R.string.live_totp_badge),
        badgeColor = AmberGold,
        headerIcon = Icons.Default.Shield,
        headerIconBg = ElectricBlue,
        testTag = "modal_totp",
        onDismiss = onDismiss,
    ) {
        // Deep code display box matching Screenshot 1
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = DeepCodeWell,
            border = BorderStroke(
                1.dp,
                when {
                    state.isInvalidInput -> CrimsonRose.copy(alpha = 0.7f)
                    state.liveResult != null -> ElectricBlue.copy(alpha = 0.55f)
                    else -> SlateBorder.copy(alpha = 0.6f)
                },
            ),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 20.dp, horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                if (state.liveResult != null) {
                    Text(
                        text = state.liveResult.formattedCode,
                        fontFamily = JetBrainsMonoFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 34.sp,
                        letterSpacing = 3.sp,
                        color = TextLightPrimary,
                        modifier = Modifier.testTag("totp_live_code_text"),
                    )
                    LinearProgressIndicator(
                        progress = { state.liveResult.progress },
                        modifier = Modifier
                            .fillMaxWidth(0.75f)
                            .height(5.dp)
                            .clip(CircleShape),
                        color = if (state.liveResult.remainingSeconds <= 5) CrimsonRose else ElectricBlue,
                        trackColor = SlateTileSurface,
                    )
                    Text(
                        text = "Refreshes in ${state.liveResult.remainingSeconds}s",
                        color = if (state.liveResult.remainingSeconds <= 5) CrimsonRose else TextLightSecondary,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                } else {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        repeat(3) {
                            Box(
                                modifier = Modifier
                                    .size(7.dp)
                                    .clip(CircleShape)
                                    .background(TextLightMuted),
                            )
                        }
                        Spacer(Modifier.width(10.dp))
                        repeat(3) {
                            Box(
                                modifier = Modifier
                                    .size(7.dp)
                                    .clip(CircleShape)
                                    .background(TextLightMuted),
                            )
                        }
                    }
                    Text(
                        text = if (state.isInvalidInput) {
                            stringResource(R.string.totp_invalid_key)
                        } else {
                            stringResource(R.string.totp_waiting)
                        },
                        color = if (state.isInvalidInput) CrimsonRose else TextLightSecondary,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }
        }

        OutlinedTextField(
            value = state.secretInput,
            onValueChange = onSecretChange,
            placeholder = { Text(stringResource(R.string.totp_hint)) },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = darkModalFieldColors(),
            trailingIcon = {
                if (state.secretInput.isNotEmpty()) {
                    IconButton(onClick = onClear) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = stringResource(R.string.clear),
                            tint = TextLightSecondary,
                        )
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("totp_secret_input"),
        )

        Text(
            text = "${state.secretInput.trim().length} characters",
            color = TextLightMuted,
            style = MaterialTheme.typography.bodyMedium,
            fontSize = 12.sp,
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            OutlinedTextField(
                value = state.issuerInput,
                onValueChange = onIssuerChange,
                placeholder = { Text("Issuer (e.g. GitHub)") },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = darkModalFieldColors(),
                modifier = Modifier
                    .weight(1f)
                    .testTag("totp_issuer_input"),
            )
            OutlinedTextField(
                value = state.labelInput,
                onValueChange = onLabelChange,
                placeholder = { Text("Account") },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = darkModalFieldColors(),
                modifier = Modifier
                    .weight(1f)
                    .testTag("totp_account_input"),
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Button(
                onClick = onPasteKey,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("totp_paste_button"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ElectricBlue,
                    contentColor = Color.White,
                ),
                contentPadding = PaddingValues(horizontal = 8.dp),
            ) {
                Icon(Icons.Default.ContentPaste, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(5.dp))
                Text(stringResource(R.string.totp_paste_key), maxLines = 1, fontSize = 13.sp)
            }

            Surface(
                onClick = { state.liveResult?.code?.let(onCopyOtp) },
                enabled = state.liveResult != null,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("totp_copy_button"),
                shape = RoundedCornerShape(12.dp),
                color = AmberGoldSubtle.copy(alpha = if (state.liveResult != null) 0.55f else 0.25f),
                border = BorderStroke(1.dp, AmberGold.copy(alpha = if (state.liveResult != null) 0.8f else 0.3f)),
            ) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 8.dp)) {
                    Text(
                        text = stringResource(R.string.totp_copy_otp),
                        color = if (state.liveResult != null) Color(0xFFFFD885) else TextLightMuted,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 13.sp,
                        maxLines = 1,
                    )
                }
            }

            Surface(
                onClick = onDismiss,
                modifier = Modifier
                    .weight(0.85f)
                    .heightIn(min = 48.dp)
                    .testTag("totp_back_button"),
                shape = RoundedCornerShape(12.dp),
                color = SlateTileSurface,
                border = BorderStroke(1.dp, SlateBorder),
            ) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 8.dp),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = null,
                        tint = TextLightPrimary,
                        modifier = Modifier.size(15.dp),
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = stringResource(R.string.back),
                        color = TextLightPrimary,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 13.sp,
                    )
                }
            }
        }

        Button(
            onClick = onSaveToVault,
            enabled = state.liveResult != null,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .testTag("totp_save_button"),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = EmeraldGreen,
                contentColor = Color.White,
                disabledContainerColor = SlateTileSurface,
                disabledContentColor = TextLightMuted,
            ),
        ) {
            Icon(Icons.Default.Save, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text(stringResource(R.string.totp_save_vault), fontWeight = FontWeight.Bold)
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PasswordVaultModal(
    visible: Boolean,
    state: PasswordModalState,
    onServiceChange: (String) -> Unit,
    onUsernameChange: (String) -> Unit,
    onLengthChange: (Int) -> Unit,
    onToggleUpper: () -> Unit,
    onToggleLower: () -> Unit,
    onToggleDigits: () -> Unit,
    onToggleSymbols: () -> Unit,
    onRegenerate: () -> Unit,
    onCopy: (String) -> Unit,
    onSave: () -> Unit,
    onDismiss: () -> Unit,
) {
    val strengthColor = when (state.strength) {
        PasswordStrength.WEAK -> CrimsonRose
        PasswordStrength.FAIR -> AmberGold
        PasswordStrength.STRONG -> ElectricBlue
        PasswordStrength.VERY_STRONG -> EmeraldGreen
    }

    KeyGuardModalShell(
        visible = visible,
        title = stringResource(R.string.pwd_title),
        subtitle = stringResource(R.string.pwd_subtitle),
        badgeText = stringResource(R.string.generator_badge),
        badgeColor = EmeraldGreen,
        headerIcon = Icons.Default.Lock,
        headerIconBg = AmberGold,
        testTag = "modal_password",
        onDismiss = onDismiss,
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = DeepCodeWell,
            border = BorderStroke(1.dp, SlateBorder),
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = state.generatedPassword,
                        fontFamily = JetBrainsMonoFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp,
                        color = TextLightPrimary,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("pwd_generated_text"),
                    )
                    IconButton(
                        onClick = onRegenerate,
                        modifier = Modifier.testTag("pwd_regenerate_icon"),
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = stringResource(R.string.pwd_generate),
                            tint = ElectricBlue,
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    LinearProgressIndicator(
                        progress = { state.strength.scoreFraction },
                        modifier = Modifier
                            .weight(1f)
                            .height(5.dp)
                            .clip(CircleShape),
                        color = strengthColor,
                        trackColor = SlateTileSurface,
                    )
                    Text(
                        text = state.strength.label,
                        color = strengthColor,
                        style = MaterialTheme.typography.labelSmall,
                    )
                }
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text("Length", color = TextLightSecondary, style = MaterialTheme.typography.bodyMedium)
                Text(
                    "${state.length} chars",
                    color = ElectricBlue,
                    style = MaterialTheme.typography.labelLarge,
                )
            }
            Slider(
                value = state.length.toFloat(),
                onValueChange = { onLengthChange(it.toInt()) },
                valueRange = 8f..32f,
                colors = SliderDefaults.colors(
                    thumbColor = ElectricBlue,
                    activeTrackColor = ElectricBlue,
                    inactiveTrackColor = SlateTileSurface,
                ),
            )
        }

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            CharOptionChip("A-Z", state.includeUpper, onToggleUpper)
            CharOptionChip("a-z", state.includeLower, onToggleLower)
            CharOptionChip("0-9", state.includeDigits, onToggleDigits)
            CharOptionChip("!@#", state.includeSymbols, onToggleSymbols)
        }

        OutlinedTextField(
            value = state.serviceInput,
            onValueChange = onServiceChange,
            placeholder = { Text(stringResource(R.string.pwd_service_hint)) },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = darkModalFieldColors(),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("pwd_service_input"),
        )

        OutlinedTextField(
            value = state.usernameInput,
            onValueChange = onUsernameChange,
            placeholder = { Text(stringResource(R.string.pwd_username_hint)) },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = darkModalFieldColors(),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("pwd_username_input"),
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            OutlinedButton(
                onClick = onDismiss,
                modifier = Modifier
                    .weight(0.9f)
                    .heightIn(min = 48.dp)
                    .testTag("pwd_back_button"),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, SlateBorder),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = SlateTileSurface,
                    contentColor = TextLightPrimary,
                ),
            ) {
                Text(stringResource(R.string.back))
            }

            Button(
                onClick = { onCopy(state.generatedPassword) },
                modifier = Modifier
                    .weight(0.9f)
                    .heightIn(min = 48.dp)
                    .testTag("pwd_copy_button"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ElectricBlue,
                    contentColor = Color.White,
                ),
            ) {
                Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(5.dp))
                Text(stringResource(R.string.pwd_copy))
            }

            Button(
                onClick = onSave,
                modifier = Modifier
                    .weight(1.1f)
                    .heightIn(min = 48.dp)
                    .testTag("pwd_save_button"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = EmeraldGreen,
                    contentColor = Color.White,
                ),
            ) {
                Icon(Icons.Default.Save, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(5.dp))
                Text(stringResource(R.string.save))
            }
        }
    }
}

@Composable
private fun CharOptionChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = {
            Text(
                text = label,
                fontFamily = JetBrainsMonoFontFamily,
                fontWeight = FontWeight.SemiBold,
            )
        },
        modifier = Modifier.heightIn(min = 48.dp),
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = ElectricBlue.copy(alpha = 0.22f),
            selectedLabelColor = ElectricBlue,
            containerColor = SlateTileSurface,
            labelColor = TextLightSecondary,
        ),
        border = FilterChipDefaults.filterChipBorder(
            enabled = true,
            selected = selected,
            borderColor = SlateBorder,
            selectedBorderColor = ElectricBlue,
        ),
    )
}

@Composable
fun TokenStudioModal(
    visible: Boolean,
    state: TokenModalState,
    onHashInputChange: (String) -> Unit,
    onRegenerateAll: () -> Unit,
    onCopy: (String) -> Unit,
    onDismiss: () -> Unit,
) {
    KeyGuardModalShell(
        visible = visible,
        title = stringResource(R.string.token_title),
        subtitle = stringResource(R.string.token_subtitle),
        badgeText = stringResource(R.string.generator_badge),
        badgeColor = CyanAccent,
        headerIcon = Icons.Default.Key,
        headerIconBg = CyanAccent,
        testTag = "modal_token",
        onDismiss = onDismiss,
    ) {
        TokenValueWell(title = "RFC 4122 UUID", value = state.uuidValue, onCopy = { onCopy(state.uuidValue) })
        TokenValueWell(title = "Base32 2FA Secret", value = state.base32KeyValue, onCopy = { onCopy(state.base32KeyValue) })
        TokenValueWell(title = "Hex Secret Token", value = state.hexTokenValue, onCopy = { onCopy(state.hexTokenValue) })

        OutlinedTextField(
            value = state.hashInput,
            onValueChange = onHashInputChange,
            placeholder = { Text("Enter text to compute SHA-256 digest…") },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = darkModalFieldColors(),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("token_sha_input"),
        )

        if (state.sha256Output.isNotEmpty()) {
            TokenValueWell(
                title = "SHA-256 Digest",
                value = state.sha256Output,
                onCopy = { onCopy(state.sha256Output) },
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            OutlinedButton(
                onClick = onDismiss,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("token_back_button"),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, SlateBorder),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = SlateTileSurface,
                    contentColor = TextLightPrimary,
                ),
            ) {
                Text(stringResource(R.string.back))
            }
            Button(
                onClick = onRegenerateAll,
                modifier = Modifier
                    .weight(1.3f)
                    .heightIn(min = 48.dp)
                    .testTag("token_regenerate_button"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ElectricBlue,
                    contentColor = Color.White,
                ),
            ) {
                Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Generate Fresh")
            }
        }
    }
}

@Composable
private fun TokenValueWell(
    title: String,
    value: String,
    onCopy: () -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = DeepCodeWell,
        border = BorderStroke(1.dp, SlateBorder.copy(alpha = 0.7f)),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 12.dp, top = 8.dp, bottom = 8.dp, end = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    color = CyanAccent,
                    style = MaterialTheme.typography.labelSmall,
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = value,
                    fontFamily = JetBrainsMonoFontFamily,
                    color = TextLightPrimary,
                    fontSize = 12.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            IconButton(onClick = onCopy) {
                Icon(
                    imageVector = Icons.Default.ContentCopy,
                    contentDescription = stringResource(R.string.cd_copy_value),
                    tint = TextLightSecondary,
                    modifier = Modifier.size(19.dp),
                )
            }
        }
    }
}

@Composable
fun IdentityNotesModal(
    visible: Boolean,
    state: IdentityModalState,
    onCategoryChange: (String) -> Unit,
    onLabelChange: (String) -> Unit,
    onValueChange: (String) -> Unit,
    onSuggestAlias: () -> Unit,
    onPasteValue: () -> Unit,
    onSave: () -> Unit,
    onDismiss: () -> Unit,
) {
    KeyGuardModalShell(
        visible = visible,
        title = stringResource(R.string.identity_title),
        subtitle = stringResource(R.string.identity_subtitle),
        badgeText = stringResource(R.string.identity_badge),
        badgeColor = VioletAccent,
        headerIcon = Icons.Default.Badge,
        headerIconBg = VioletAccent,
        testTag = "modal_identity",
        onDismiss = onDismiss,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            listOf("Name & Alias", "Contact Note").forEach { cat ->
                val selected = state.category == cat
                Surface(
                    onClick = { onCategoryChange(cat) },
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = if (selected) ElectricBlue.copy(alpha = 0.2f) else SlateTileSurface,
                    border = BorderStroke(1.dp, if (selected) ElectricBlue else SlateBorder),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = cat,
                            color = if (selected) ElectricBlue else TextLightSecondary,
                            style = MaterialTheme.typography.labelLarge,
                        )
                    }
                }
            }
        }

        OutlinedTextField(
            value = state.labelInput,
            onValueChange = onLabelChange,
            placeholder = {
                Text(
                    if (state.category == "Name & Alias") "Label (e.g. Gaming Handle)"
                    else "Label (e.g. Recovery Email)"
                )
            },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = darkModalFieldColors(),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("identity_label_input"),
        )

        OutlinedTextField(
            value = state.valueInput,
            onValueChange = onValueChange,
            placeholder = {
                Text(
                    if (state.category == "Name & Alias") "Display name or alias…"
                    else "Phone number, backup email, or note…"
                )
            },
            minLines = 2,
            maxLines = 3,
            shape = RoundedCornerShape(14.dp),
            colors = darkModalFieldColors(),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("identity_value_input"),
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            OutlinedButton(
                onClick = onSuggestAlias,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("identity_suggest_button"),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, VioletAccent.copy(alpha = 0.7f)),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = VioletAccent.copy(alpha = 0.14f),
                    contentColor = Color(0xFFDAB8FF),
                ),
            ) {
                Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text("Suggest Alias")
            }

            OutlinedButton(
                onClick = onPasteValue,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("identity_paste_button"),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, EmeraldGreen.copy(alpha = 0.7f)),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = EmeraldGreen.copy(alpha = 0.12f),
                    contentColor = EmeraldGreen,
                ),
            ) {
                Icon(Icons.Default.ContentPaste, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text("Paste")
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            OutlinedButton(
                onClick = onDismiss,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("identity_back_button"),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, SlateBorder),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = SlateTileSurface,
                    contentColor = TextLightPrimary,
                ),
            ) {
                Text(stringResource(R.string.back))
            }
            Button(
                onClick = onSave,
                modifier = Modifier
                    .weight(1.2f)
                    .heightIn(min = 48.dp)
                    .testTag("identity_save_button"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ElectricBlue,
                    contentColor = Color.White,
                ),
            ) {
                Icon(Icons.Default.Save, contentDescription = null, modifier = Modifier.size(17.dp))
                Spacer(Modifier.width(6.dp))
                Text(stringResource(R.string.save))
            }
        }
    }
}

@Composable
fun HelpGuideModal(
    visible: Boolean,
    onDismiss: () -> Unit,
) {
    KeyGuardModalShell(
        visible = visible,
        title = stringResource(R.string.settings_help_support),
        subtitle = "Offline personal security toolkit guide & best practices",
        badgeText = stringResource(R.string.guide_badge),
        badgeColor = ElectricBlue,
        headerIcon = Icons.AutoMirrored.Filled.HelpOutline,
        headerIconBg = CrimsonRose,
        testTag = "modal_help",
        onDismiss = onDismiss,
    ) {
        val tips = listOf(
            "Live 2FA TOTP" to "Paste any standard Base32 secret key or otpauth:// link to generate RFC 6238 6-digit verification codes offline every 30 seconds.",
            "Unique Passwords" to "Use the Password Vault generator with 16+ characters and mixed symbols for every account to prevent credential stuffing.",
            "Device-Local Vault" to "All 2FA keys, passwords, and identity notes stay on your device only. Use All Clear & Reset anytime to wipe local storage.",
        )
        tips.forEach { (heading, body) ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = DeepCodeWell,
                border = BorderStroke(1.dp, SlateBorder.copy(alpha = 0.7f)),
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(heading, color = ElectricBlue, style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(4.dp))
                    Text(body, color = TextLightSecondary, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }

        Button(
            onClick = onDismiss,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .testTag("help_close_button"),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = ElectricBlue,
                contentColor = Color.White,
            ),
        ) {
            Text("Got it")
        }
    }
}

@Composable
fun ResetConfirmModal(
    visible: Boolean,
    onConfirmReset: () -> Unit,
    onDismiss: () -> Unit,
) {
    KeyGuardModalShell(
        visible = visible,
        title = stringResource(R.string.reset_title),
        subtitle = "Confirm permanent local data wipe",
        badgeText = "WARNING",
        badgeColor = CrimsonRose,
        headerIcon = Icons.Default.DeleteOutline,
        headerIconBg = CrimsonRose,
        testTag = "modal_reset_confirm",
        onDismiss = onDismiss,
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            color = CrimsonSurface,
            border = BorderStroke(1.dp, CrimsonBorder),
        ) {
            Text(
                text = stringResource(R.string.reset_message),
                color = Color(0xFFFFD0D9),
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Start,
                modifier = Modifier.padding(14.dp),
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            OutlinedButton(
                onClick = onDismiss,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("reset_cancel_button"),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, SlateBorder),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = SlateTileSurface,
                    contentColor = TextLightPrimary,
                ),
            ) {
                Text(stringResource(R.string.cancel))
            }
            Button(
                onClick = onConfirmReset,
                modifier = Modifier
                    .weight(1.2f)
                    .heightIn(min = 48.dp)
                    .testTag("reset_confirm_button"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = CrimsonRose,
                    contentColor = Color.White,
                ),
            ) {
                Text(stringResource(R.string.reset_confirm), fontWeight = FontWeight.Bold)
            }
        }
    }
}
