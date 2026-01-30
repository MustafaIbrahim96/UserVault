package com.mustafa.uservault.ui.feature.input.component

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mustafa.uservault.R
import com.mustafa.uservault.ui.designsystem.component.Icon
import com.mustafa.uservault.ui.designsystem.theme.Theme
import com.mustafa.uservault.ui.designsystem.theme.UserVaultTheme
import com.mustafa.uservault.ui.feature.theme.SettingsViewModel

@Composable
fun ThemeSwitch(
    modifier: Modifier = Modifier,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val isDarkTheme by viewModel.isDarkMode.collectAsStateWithLifecycle()

    ThemeSwitchContent(
        isDarkTheme = isDarkTheme,
        onThemeToggle = viewModel::toggleDarkMode,
        modifier = modifier
    )
}

@Composable
fun ThemeSwitchContent(
    isDarkTheme: Boolean,
    onThemeToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor by animateColorAsState(
        targetValue = if (isDarkTheme) Theme.colors.surfaceVariant else Theme.colors.surface,
        animationSpec = tween(300),
        label = "background"
    )

    val alignment by animateAlignmentAsState(
        targetAlignment = if (isDarkTheme) Alignment.CenterEnd else Alignment.CenterStart
    )

    val iconRotation by animateFloatAsState(
        targetValue = if (isDarkTheme) 180f else 0f,
        animationSpec = tween(300),
        label = "icon rotation"
    )

    val iconScale by animateFloatAsState(
        targetValue = 1f,
        animationSpec = tween(150),
        label = "icon scale"
    )

    Box(
        modifier = modifier
            .size(width = 72.dp, height = 40.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(backgroundColor)
            .border(
                width = 1.dp,
                color = Theme.colors.blueAccent.copy(alpha = 0.3f),
                shape = RoundedCornerShape(20.dp)
            )
            .clickable(onClick = onThemeToggle)
            .padding(4.dp)
    ) {
        Box(
            modifier = Modifier
                .align(alignment)
                .size(32.dp)
                .clip(CircleShape)
                .background(Theme.colors.blueAccent),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(
                    if (isDarkTheme) R.drawable.ic_dark else R.drawable.ic_light
                ),
                contentDescription = if (isDarkTheme) "Dark Mode" else "Light Mode",
                tint = Theme.colors.background,
                modifier = Modifier
                    .size(20.dp)
                    .rotate(iconRotation)
                    .scale(iconScale)
            )
        }
    }
}

@Preview
@Composable
fun ThemeSwitchPreview() {
    UserVaultTheme {
        ThemeSwitchContent(
            isDarkTheme = false,
            onThemeToggle = {}
        )
    }
}