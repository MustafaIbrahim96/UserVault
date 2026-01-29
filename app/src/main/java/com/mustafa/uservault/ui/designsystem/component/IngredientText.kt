package com.mustafa.uservault.ui.designsystem.component

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.tooling.preview.Preview
import com.mustafa.uservault.ui.designsystem.theme.Theme
import com.mustafa.uservault.ui.designsystem.theme.UserVaultTheme

@Composable
fun IngredientText(modifier: Modifier = Modifier, title: String) {
    Text(
        text = title, style = Theme.textStyle.headline.large.copy(
            brush = Brush.linearGradient(
                colors = listOf(
                    Theme.colors.navyBlue, Theme.colors.oceanBlue
                )
            )
        ), modifier = modifier
    )
}

@Preview
@Composable
private fun IngredientTextPreview() {
    Column {
        UserVaultTheme(isDarkTheme = false) {
            IngredientText(title = "Add New User")
        }
        UserVaultTheme(isDarkTheme = true) {
            IngredientText(title = "Add New User")
        }
    }
}