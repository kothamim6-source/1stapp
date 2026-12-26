package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContactPhone
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.KeyGuardPreferences
import com.example.ui.ActiveOverlay
import com.example.ui.theme.AmberGold
import com.example.ui.theme.AmberGoldSubtle
import com.example.ui.theme.CrimsonBorder
import com.example.ui.theme.CrimsonRose
import com.example.ui.theme.CrimsonSurface
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateHubCard
import com.example.ui.theme.SlateTileSurface
import com.example.ui.theme.TextLightPrimary
import com.example.ui.theme.TextLightSecondary
import com.example.ui.theme.VioletAccent

@Composable
fun KeyGuardLogoAvatar(
    size: Dp = 34.dp,
    modifier: Modifier = Modifier,
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_app_icon_fg_1798325472296)
    } else {
        null
    }
    Surface(
        modifier = modifier.size(size),
        shape = CircleShape,
        border = BorderStroke(1.5.dp, ElectricBlue.copy(alpha = 0.7f)),
        color = Color(0xFF051431),
    ) {
        AsyncImage(
            model = R.drawable.img_app_icon_fg_1798325472296,
            contentDescription = stringResource(R.string.cd_app_logo),
            placeholder = previewPainter,
            error = previewPainter,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .clip(CircleShape),
        )
    }
}

@Composable
fun ProOutlineBadge(
    text: String = stringResource(R.string.pro_badge),
    color: Color = AmberGold,
) {
    Surface(
        shape = RoundedCornerShape(50),
        color = color.copy(alpha = 0.14f),
        border = BorderStroke(1.dp, color.copy(alpha = 0.65f)),
    ) {
        Text(
            text = text,
            color = color,
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp),
        )
    }
}

@Composable
fun QuickHubOverlay(
    visible: Boolean,
    onDismiss: () -> Unit,
    onOpenOverlay: (ActiveOverlay) -> Unit,
    onSyncTimers: () -> Unit,
) {
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn() + scaleIn(initialScale = 0.94f),
        exit = fadeOut() + scaleOut(targetScale = 0.94f),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.56f))
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onDismiss,
                )
                .padding(horizontal = 16.dp, vertical = 24.dp),
            contentAlignment = Alignment.TopEnd,
        ) {
            Surface(
                modifier = Modifier
                    .padding(top = 52.dp)
                    .widthIn(min = 290.dp, max = 350.dp)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = {},
                    )
                    .testTag("quick_hub_card"),
                shape = RoundedCornerShape(24.dp),
                color = SlateHubCard.copy(alpha = 0.97f),
                border = BorderStroke(1.dp, SlateBorder),
                shadowElevation = 18.dp,
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        KeyGuardLogoAvatar(size = 34.dp)
                        Spacer(Modifier.width(10.dp))
                        Text(
                            text = stringResource(R.string.hub_title),
                            color = TextLightPrimary,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                        )
                        Spacer(Modifier.width(8.dp))
                        ProOutlineBadge()
                        Spacer(Modifier.weight(1f))
                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier.testTag("hub_close_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = stringResource(R.string.cd_close_dialog),
                                tint = TextLightSecondary,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                    }

                    Button(
                        onClick = { onOpenOverlay(ActiveOverlay.TotpModal) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("hub_quick_2fa_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CrimsonRose,
                            contentColor = Color.White,
                        ),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Default.Bolt,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.hub_quick_2fa),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        HubGridTile(
                            label = stringResource(R.string.hub_uid_token),
                            icon = Icons.Default.Key,
                            iconTint = CyanAccent,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("hub_tile_token"),
                            onClick = { onOpenOverlay(ActiveOverlay.TokenModal) },
                        )
                        HubGridTile(
                            label = stringResource(R.string.hub_passwords),
                            icon = Icons.Default.Lock,
                            iconTint = AmberGold,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("hub_tile_password"),
                            onClick = { onOpenOverlay(ActiveOverlay.PasswordModal) },
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        HubGridTile(
                            label = stringResource(R.string.hub_2fa_keys),
                            icon = Icons.Default.Shield,
                            iconTint = ElectricBlue,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("hub_tile_2fa"),
                            onClick = { onOpenOverlay(ActiveOverlay.TotpModal) },
                        )
                        HubGridTile(
                            label = stringResource(R.string.hub_contact_set),
                            icon = Icons.Default.ContactPhone,
                            iconTint = EmeraldGreen,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("hub_tile_contact"),
                            onClick = {
                                onOpenOverlay(ActiveOverlay.IdentityModal("Contact Note"))
                            },
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        HubGridTile(
                            label = stringResource(R.string.hub_name_set),
                            icon = Icons.Default.Badge,
                            iconTint = VioletAccent,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("hub_tile_name"),
                            onClick = {
                                onOpenOverlay(ActiveOverlay.IdentityModal("Name & Alias"))
                            },
                        )
                        HubGridTile(
                            label = stringResource(R.string.hub_reload),
                            icon = Icons.Default.Refresh,
                            iconTint = TextLightPrimary,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("hub_tile_reload"),
                            onClick = onSyncTimers,
                        )
                    }

                    Surface(
                        onClick = { onOpenOverlay(ActiveOverlay.SettingsMenu) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("hub_settings_button"),
                        shape = RoundedCornerShape(14.dp),
                        color = AmberGoldSubtle.copy(alpha = 0.85f),
                        border = BorderStroke(1.dp, AmberGold.copy(alpha = 0.55f)),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(
                                imageVector = Icons.Default.Settings,
                                contentDescription = null,
                                tint = AmberGold,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = stringResource(R.string.hub_settings),
                                color = Color(0xFFFFE5AE),
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HubGridTile(
    label: String,
    icon: ImageVector,
    iconTint: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        modifier = modifier.heightIn(min = 48.dp),
        shape = RoundedCornerShape(14.dp),
        color = SlateTileSurface,
        border = BorderStroke(1.dp, SlateBorder.copy(alpha = 0.7f)),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(18.dp),
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = label,
                color = TextLightPrimary,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
fun SettingsMenuOverlay(
    visible: Boolean,
    preferences: KeyGuardPreferences,
    onDismiss: () -> Unit,
    onBackToHub: () -> Unit,
    onOpenOverlay: (ActiveOverlay) -> Unit,
    onToggleMaskSecrets: (Boolean) -> Unit,
    onToggleLightBackdrop: (Boolean) -> Unit,
) {
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn() + scaleIn(initialScale = 0.94f),
        exit = fadeOut() + scaleOut(targetScale = 0.94f),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.56f))
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onDismiss,
                )
                .padding(horizontal = 16.dp, vertical = 24.dp),
            contentAlignment = Alignment.TopEnd,
        ) {
            Surface(
                modifier = Modifier
                    .padding(top = 52.dp)
                    .widthIn(min = 290.dp, max = 350.dp)
                    .heightIn(max = 560.dp)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = {},
                    )
                    .testTag("settings_menu_card"),
                shape = RoundedCornerShape(24.dp),
                color = SlateHubCard.copy(alpha = 0.98f),
                border = BorderStroke(1.dp, SlateBorder),
                shadowElevation = 18.dp,
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        KeyGuardLogoAvatar(size = 34.dp)
                        Spacer(Modifier.width(10.dp))
                        Text(
                            text = stringResource(R.string.settings_title),
                            color = TextLightPrimary,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                        )
                        Spacer(Modifier.width(8.dp))
                        ProOutlineBadge()
                        Spacer(Modifier.weight(1f))
                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier.testTag("settings_close_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = stringResource(R.string.cd_close_dialog),
                                tint = TextLightSecondary,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .clickable(onClick = onBackToHub)
                            .padding(horizontal = 6.dp)
                            .testTag("settings_back_to_menu"),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.cd_back),
                            tint = ElectricBlue,
                            modifier = Modifier.size(16.dp),
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.settings_back_menu),
                            color = ElectricBlue,
                            style = MaterialTheme.typography.labelLarge,
                        )
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        SettingsActionRow(
                            label = stringResource(R.string.settings_2fa_otp),
                            icon = Icons.Default.Key,
                            tint = TextLightPrimary,
                            textColor = ElectricBlue,
                            testTag = "settings_row_2fa",
                            onClick = { onOpenOverlay(ActiveOverlay.TotpModal) },
                        )
                        SettingsActionRow(
                            label = stringResource(R.string.settings_token_gen),
                            icon = Icons.Default.Shield,
                            tint = CyanAccent,
                            textColor = CyanAccent,
                            testTag = "settings_row_token",
                            onClick = { onOpenOverlay(ActiveOverlay.TokenModal) },
                        )
                        SettingsActionRow(
                            label = stringResource(R.string.settings_name_set),
                            icon = Icons.Default.Badge,
                            tint = VioletAccent,
                            textColor = VioletAccent,
                            testTag = "settings_row_name",
                            onClick = { onOpenOverlay(ActiveOverlay.IdentityModal("Name & Alias")) },
                        )
                        SettingsActionRow(
                            label = stringResource(R.string.settings_password_gen),
                            icon = Icons.Default.Lock,
                            tint = AmberGold,
                            textColor = AmberGold,
                            testTag = "settings_row_password",
                            onClick = { onOpenOverlay(ActiveOverlay.PasswordModal) },
                        )
                        SettingsActionRow(
                            label = stringResource(R.string.settings_contact_notes),
                            icon = Icons.Default.ContactPhone,
                            tint = EmeraldGreen,
                            textColor = EmeraldGreen,
                            testTag = "settings_row_contact",
                            onClick = { onOpenOverlay(ActiveOverlay.IdentityModal("Contact Note")) },
                        )

                        SettingsSwitchRow(
                            label = stringResource(R.string.settings_mask_secrets),
                            icon = Icons.Default.VisibilityOff,
                            tint = TextLightPrimary,
                            checked = preferences.maskSecrets,
                            testTag = "settings_switch_mask",
                            onCheckedChange = onToggleMaskSecrets,
                        )
                        SettingsSwitchRow(
                            label = stringResource(R.string.settings_light_workspace),
                            icon = Icons.Default.LightMode,
                            tint = AmberGold,
                            checked = preferences.lightBackdrop,
                            testTag = "settings_switch_backdrop",
                            onCheckedChange = onToggleLightBackdrop,
                        )

                        SettingsActionRow(
                            label = stringResource(R.string.settings_help_support),
                            icon = Icons.Default.HelpOutline,
                            tint = CrimsonRose,
                            textColor = TextLightPrimary,
                            testTag = "settings_row_help",
                            onClick = { onOpenOverlay(ActiveOverlay.HelpModal) },
                        )

                        Surface(
                            onClick = { onOpenOverlay(ActiveOverlay.ResetConfirmModal) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("settings_row_reset"),
                            shape = RoundedCornerShape(14.dp),
                            color = CrimsonSurface,
                            border = BorderStroke(1.dp, CrimsonBorder),
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(
                                    imageVector = Icons.Default.DeleteOutline,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp),
                                )
                                Spacer(Modifier.width(12.dp))
                                Text(
                                    text = stringResource(R.string.settings_all_clear),
                                    color = Color(0xFFFFB4C2),
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = FontWeight.SemiBold,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsActionRow(
    label: String,
    icon: ImageVector,
    tint: Color,
    textColor: Color,
    testTag: String,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .testTag(testTag),
        shape = RoundedCornerShape(14.dp),
        color = SlateTileSurface,
        border = BorderStroke(1.dp, SlateBorder.copy(alpha = 0.65f)),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(19.dp),
            )
            Spacer(Modifier.width(12.dp))
            Text(
                text = label,
                color = textColor,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun SettingsSwitchRow(
    label: String,
    icon: ImageVector,
    tint: Color,
    checked: Boolean,
    testTag: String,
    onCheckedChange: (Boolean) -> Unit,
) {
    Surface(
        onClick = { onCheckedChange(!checked) },
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .testTag(testTag),
        shape = RoundedCornerShape(14.dp),
        color = SlateTileSurface,
        border = BorderStroke(1.dp, SlateBorder.copy(alpha = 0.65f)),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(19.dp),
            )
            Spacer(Modifier.width(12.dp))
            Text(
                text = label,
                color = TextLightPrimary,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                modifier = Modifier.weight(1f),
            )
            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = ElectricBlue,
                    uncheckedThumbColor = TextLightSecondary,
                    uncheckedTrackColor = SlateBorder,
                ),
            )
        }
    }
}
