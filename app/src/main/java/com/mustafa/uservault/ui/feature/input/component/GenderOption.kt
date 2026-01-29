package com.mustafa.uservault.ui.feature.input.component

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mustafa.uservault.ui.designsystem.component.RadioButton
import com.mustafa.uservault.ui.designsystem.component.Text
import com.mustafa.uservault.ui.designsystem.theme.Theme

@Composable
fun GenderOption(
    text: String, selected: Boolean, onClick: () -> Unit, enabled: Boolean
) {
    Row(
        verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(4.dp)
    ) {
        RadioButton(
            selected = selected,
            onClick = onClick,
            enabled = enabled,
        )
        Text(
            text = text,
            modifier = Modifier.padding(start = 4.dp),
            style = Theme.textStyle.body.medium,
            color = if (selected) Theme.colors.blueAccent else Theme.colors.textPrimary
        )
    }
}