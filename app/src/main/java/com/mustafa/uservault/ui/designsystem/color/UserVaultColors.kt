package com.mustafa.uservault.ui.designsystem.color

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class UserVaultColors (
    val primary: Color,
    val secondary: Color,
    val primaryVariant: Color,
)

val LocalUserVaultColors = staticCompositionLocalOf { lightThemeColors }