package com.mustafa.uservault.ui.feature.input.component

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.mustafa.uservault.ui.designsystem.component.Text
import com.mustafa.uservault.ui.designsystem.theme.Theme

@Composable
fun WelcomeIngredientText(modifier: Modifier = Modifier) {
    Text(
        text = "Add New User", style = Theme.textStyle.headline.large.copy(
            brush = Brush.linearGradient(
                colors = listOf(
                    Theme.colors.oceanBlue, Theme.colors.tealBlue
                )
            )
        ), modifier = modifier.padding(vertical = 24.dp)
    )
}