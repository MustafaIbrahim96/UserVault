package com.mustafa.uservault.ui.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.mustafa.uservault.ui.designsystem.color.LocalUserVaultColors
import com.mustafa.uservault.ui.designsystem.color.darkThemeColors
import com.mustafa.uservault.ui.designsystem.color.lightThemeColors

@Composable
fun UserVaultTheme(
    isDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val theme = if (isDarkTheme) darkThemeColors else lightThemeColors
    CompositionLocalProvider(
        LocalUserVaultColors provides theme,
        ) {
        content()
    }
}