package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val KeyGuardDarkColorScheme = darkColorScheme(
    primary = ElectricBlue,
    onPrimary = Color.White,
    primaryContainer = SlateTileSurface,
    onPrimaryContainer = TextLightPrimary,
    secondary = AmberGold,
    onSecondary = Color(0xFF1A1405),
    secondaryContainer = AmberGoldSubtle,
    onSecondaryContainer = Color(0xFFFFE6B0),
    tertiary = EmeraldGreen,
    onTertiary = Color.White,
    background = ObsidianBg,
    onBackground = TextLightPrimary,
    surface = SlateHubCard,
    onSurface = TextLightPrimary,
    surfaceVariant = SlateTileSurface,
    onSurfaceVariant = TextLightSecondary,
    outline = SlateBorder,
    error = CrimsonRose,
    onError = Color.White,
    errorContainer = CrimsonSurface,
    onErrorContainer = Color(0xFFFFB4C2),
)

private val KeyGuardLightColorScheme = lightColorScheme(
    primary = ElectricBlue,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE0F1FF),
    onPrimaryContainer = Color(0xFF00274A),
    secondary = AmberGold,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFF0D4),
    onSecondaryContainer = Color(0xFF472F00),
    tertiary = EmeraldGreen,
    onTertiary = Color.White,
    background = LightWorkspaceBg,
    onBackground = TextDarkPrimary,
    surface = LightWorkspaceSurface,
    onSurface = TextDarkPrimary,
    surfaceVariant = Color(0xFFEBF0F7),
    onSurfaceVariant = TextDarkSecondary,
    outline = LightWorkspaceBorder,
    error = CrimsonRose,
    onError = Color.White,
    errorContainer = Color(0xFFFFE4EA),
    onErrorContainer = Color(0xFF6B071F),
)

@Composable
fun KeyGuardTheme(
    lightBackdrop: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (lightBackdrop) KeyGuardLightColorScheme else KeyGuardDarkColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = KeyGuardTypography,
        content = content,
    )
}
