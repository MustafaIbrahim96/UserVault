package com.mustafa.uservault.ui.feature.input.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.mustafa.uservault.ui.designsystem.component.OutlinedTextField
import com.mustafa.uservault.ui.designsystem.component.Text
import com.mustafa.uservault.ui.designsystem.theme.Theme

@Composable
fun InputTextField(
    modifier: Modifier = Modifier,
    value: String,
    onValueChange: (String) -> Unit,
    textLabel: String,
    textPlaceholder: String,
    isError: Boolean,
    isEnable: Boolean,
    supportingText: String?,
    leadingIcon: (@Composable () -> Unit)? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = {
            Text(
                textLabel,
                style = Theme.textStyle.label.medium,
                color = Theme.colors.labelColor
            )
        },
        placeholder = {
            Text(
                textPlaceholder,
                style = Theme.textStyle.label.small,
                color = Theme.colors.textSecondary
            )
        },
        leadingIcon = {
            leadingIcon?.invoke()
        },
        isError = isError,

        supportingText = {
            supportingText?.let {
                Text(it, style = Theme.textStyle.label.small, color = Theme.colors.error)
            }
        },
        enabled = isEnable,
        modifier = modifier.fillMaxWidth(),
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = Theme.colors.textPrimary,
            unfocusedTextColor = Theme.colors.textPrimary,
            disabledTextColor = Theme.colors.textSecondary,
            focusedBorderColor = Theme.colors.blueAccent,
            unfocusedBorderColor = Theme.colors.textFieldBorder,
            focusedLabelColor = Theme.colors.labelColorFocused,
            unfocusedLabelColor = Theme.colors.labelColor,
            cursorColor = Theme.colors.blueAccent,
            focusedLeadingIconColor = Theme.colors.skyBlue,
            unfocusedLeadingIconColor = Theme.colors.textSecondary,
        )
    )
}