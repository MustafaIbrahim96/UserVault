package com.mustafa.uservault.ui.feature.setting.dialog

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.mustafa.uservault.R
import com.mustafa.uservault.domain.model.Language
import com.mustafa.uservault.ui.designsystem.component.Card
import com.mustafa.uservault.ui.designsystem.component.RadioButton
import com.mustafa.uservault.ui.designsystem.component.Text
import com.mustafa.uservault.ui.designsystem.theme.Theme

@Composable
fun LanguageSelectionDialog(
    currentLanguage: Language,
    onLanguageSelected: (Language) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    androidx.compose.material3.AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Theme.colors.surface,
        title = {
            Text(
                text = stringResource(R.string.select_language),
                style = Theme.textStyle.title.large,
                color = Theme.colors.textPrimary
            )
        },
        text = {
            Column(
                modifier = modifier.fillMaxWidth()
            ) {
                Language.entries.forEach { language ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable { onLanguageSelected(language) },
                        border = if (language == currentLanguage) {
                            BorderStroke(2.dp, Theme.colors.blueAccent)
                        } else {
                            BorderStroke(1.dp, Theme.colors.outlinedButtonBorder)
                        }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = language.displayName,
                                style = Theme.textStyle.body.large,
                                color = if (language == currentLanguage) {
                                    Theme.colors.blueAccent
                                } else {
                                    Theme.colors.textPrimary
                                }
                            )
                            RadioButton(
                                selected = language == currentLanguage,
                                onClick = { onLanguageSelected(language) }
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            androidx.compose.material3.TextButton(onClick = onDismiss) {
                Text(
                    text = stringResource(R.string.cancel),
                    style = Theme.textStyle.body.medium,
                    color = Theme.colors.blueAccent
                )
            }
        }
    )
}