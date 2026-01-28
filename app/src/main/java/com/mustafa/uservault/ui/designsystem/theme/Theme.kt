package com.mustafa.uservault.ui.designsystem.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import com.mustafa.uservault.ui.designsystem.color.LocalUserVaultColors
import com.mustafa.uservault.ui.designsystem.color.UserVaultColors
import com.mustafa.uservault.ui.designsystem.textStyle.LocalUserVaultTextStyle
import com.mustafa.uservault.ui.designsystem.textStyle.UserVaultTextStyle

object Theme {
    val colors : UserVaultColors
    @Composable
    @ReadOnlyComposable
    get() = LocalUserVaultColors.current

    val textStyle: UserVaultTextStyle
    @Composable
    @ReadOnlyComposable
    get() = LocalUserVaultTextStyle.current
}