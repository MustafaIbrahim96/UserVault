package com.mustafa.uservault.ui.designsystem.textStyle

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle

class UserVaultTextStyle (
    val headline: SizedTextStyle,
    val title: SizedTextStyle,
    val body: SizedTextStyle,
    val label: SizedTextStyle,
)

data class SizedTextStyle(
    val large: TextStyle,
    val medium: TextStyle,
    val small: TextStyle
)

val LocalUserVaultTextStyle = staticCompositionLocalOf { DefaultTextStyle }