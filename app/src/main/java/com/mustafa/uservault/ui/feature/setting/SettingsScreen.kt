package com.mustafa.uservault.ui.feature.setting

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mustafa.uservault.R
import com.mustafa.uservault.domain.model.Language
import com.mustafa.uservault.ui.designsystem.component.Card
import com.mustafa.uservault.ui.designsystem.component.Icon
import com.mustafa.uservault.ui.designsystem.component.IconButton
import com.mustafa.uservault.ui.designsystem.component.IngredientText
import com.mustafa.uservault.ui.designsystem.component.Text
import com.mustafa.uservault.ui.designsystem.theme.Theme
import com.mustafa.uservault.ui.designsystem.theme.UserVaultTheme
import com.mustafa.uservault.ui.feature.input.component.ThemeSwitch
import com.mustafa.uservault.ui.feature.setting.dialog.LanguageSelectionDialog
import com.mustafa.uservault.ui.feature.theme.SettingsViewModel

@Composable
fun SettingsScreen(
    onNavigateBack: () -> Unit,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val isDarkMode by viewModel.isDarkMode.collectAsStateWithLifecycle()
    val currentLanguage by viewModel.currentLanguage.collectAsStateWithLifecycle()

    SettingsContent(
        isDarkMode = isDarkMode,
        currentLanguage = currentLanguage,
        onLanguageSelected = viewModel::changeLanguage,
        onNavigateBack = onNavigateBack
    )
}

@Composable
fun SettingsContent(
    isDarkMode: Boolean,
    currentLanguage: Language,
    onLanguageSelected: (Language) -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showLanguageDialog by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Theme.colors.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onNavigateBack) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.ic_back),
                    contentDescription = stringResource(R.string.back),
                    tint = Theme.colors.blueAccent
                )
            }
        }

        IngredientText(
            modifier = Modifier.padding(vertical = 24.dp),
            title =stringResource(R.string.settings)
        )

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(
                            if (isDarkMode) R.drawable.ic_dark else R.drawable.ic_light
                        ),
                        contentDescription = null,
                        tint = Theme.colors.blueAccent,
                        modifier = Modifier.padding(end = 16.dp)
                    )
                    Column {
                        Text(
                            text = stringResource(R.string.dark_mode),
                            style = Theme.textStyle.title.medium,
                            color = Theme.colors.textPrimary
                        )
                        Text(
                            text = if (isDarkMode) stringResource(R.string.enabled) else stringResource(R.string.disabled),
                            style = Theme.textStyle.body.small,
                            color = Theme.colors.textSecondary
                        )
                    }
                }
                ThemeSwitch()
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { showLanguageDialog = true }
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.ic_language),
                        contentDescription = null,
                        tint = Theme.colors.blueAccent,
                        modifier = Modifier.padding(end = 16.dp)
                    )
                    Column {
                        Text(
                            text = "Language",
                            style = Theme.textStyle.title.medium,
                            color = Theme.colors.textPrimary
                        )
                        Text(
                            text = currentLanguage.displayName,
                            style = Theme.textStyle.body.small,
                            color = Theme.colors.textSecondary
                        )
                    }
                }
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.ic_language),
                    contentDescription =stringResource(R.string.change_language),
                    tint = Theme.colors.textSecondary
                )
            }
        }
    }

    AnimatedVisibility(
        visible = showLanguageDialog,
        enter = fadeIn(),
        exit = fadeOut()
    ) {
        LanguageSelectionDialog(
            currentLanguage = currentLanguage,
            onLanguageSelected = { language ->
                onLanguageSelected(language)
                showLanguageDialog = false
            },
            onDismiss = { showLanguageDialog = false }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SettingsScreenPreview() {
    UserVaultTheme(isDarkTheme = false) {
        SettingsContent(
            isDarkMode = false,
            currentLanguage = Language.ENGLISH,
            onLanguageSelected = {},
            onNavigateBack = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SettingsScreenDarkPreview() {
    UserVaultTheme(isDarkTheme = true) {
        SettingsContent(
            isDarkMode = true,
            currentLanguage = Language.ARABIC,
            onLanguageSelected = {},
            onNavigateBack = {}
        )
    }
}