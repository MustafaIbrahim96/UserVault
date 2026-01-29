package com.mustafa.uservault.ui.designsystem.color

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class UserVaultColors(

    val blueAccent: Color,
    val blueLight: Color,
    val blueDark: Color,

    val skyBlue: Color,
    val oceanBlue: Color,
    val navyBlue: Color,
    val tealBlue: Color,
    val indigoBlue: Color,
    val periwinkle: Color,
    val cobaltBlue: Color,

    val background: Color,
    val surface: Color,
    val surfaceVariant: Color,

    val onPrimary: Color,
    val onSecondary: Color,
    val onBackground: Color,
    val onSurface: Color,

    val textPrimary: Color,
    val textSecondary: Color,
    val textFieldBorder: Color,
    val labelColor: Color,
    val labelColorFocused: Color,

    val buttonPrimary: Color,
    val buttonPrimaryContent: Color,
    val buttonSecondary: Color,
    val buttonSecondaryContent: Color,
    val buttonDisabled: Color,
    val buttonDisabledContent: Color,
    val outlinedButtonBorder: Color,
    val outlinedButtonBorderDisabled: Color,

    val error: Color,
    val success: Color,
    val warning: Color,
    val info: Color,
)

val LocalUserVaultColors = staticCompositionLocalOf { lightThemeColors }