package com.mustafa.uservault.ui.feature.input

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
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
import com.mustafa.uservault.ui.designsystem.component.Button
import com.mustafa.uservault.ui.designsystem.component.Card
import com.mustafa.uservault.ui.designsystem.component.Icon
import com.mustafa.uservault.ui.designsystem.component.IconButton
import com.mustafa.uservault.ui.designsystem.component.IngredientText
import com.mustafa.uservault.ui.designsystem.component.LoadingIcon
import com.mustafa.uservault.ui.designsystem.component.OutlinedButton
import com.mustafa.uservault.ui.designsystem.component.SnackbarHost
import com.mustafa.uservault.ui.designsystem.component.Text
import com.mustafa.uservault.ui.designsystem.theme.Theme
import com.mustafa.uservault.ui.designsystem.theme.UserVaultTheme
import com.mustafa.uservault.ui.feature.input.component.GenderOption
import com.mustafa.uservault.ui.feature.input.component.InputTextField
import kotlinx.coroutines.delay

@Composable
fun InputScreen(
    onNavigateToDisplay: () -> Unit,
    onNavigateToSettings: () -> Unit,
    viewModel: InputViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    InputContent(
        uiState = uiState,
        onNameChanged = viewModel::onNameChanged,
        onAgeChanged = viewModel::onAgeChanged,
        onJobTitleChanged = viewModel::onJobTitleChanged,
        onGenderSelected = viewModel::onGenderSelected,
        onSaveUser = viewModel::saveUser,
        onNavigateToDisplay = onNavigateToDisplay,
        onNavigateToSettings = onNavigateToSettings,
        onDismissErrorMessage = viewModel::dismissErrorMessage,
        onDismissSuccessMessage = viewModel::dismissSuccessMessage

    )
}

@Composable
fun InputContent(
    uiState: InputUiState,
    onNameChanged: (String) -> Unit,
    onAgeChanged: (String) -> Unit,
    onJobTitleChanged: (String) -> Unit,
    onGenderSelected: (String) -> Unit,
    onSaveUser: () -> Unit,
    onNavigateToDisplay: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onDismissErrorMessage: () -> Unit,
    onDismissSuccessMessage: () -> Unit,
    modifier: Modifier = Modifier
) {
    LaunchedEffect(uiState.isSaved) {
        if (uiState.isSaved) {
            delay(1000)
            onDismissSuccessMessage()
            onNavigateToDisplay()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Theme.colors.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.End
        ) {
            IconButton(onClick = onNavigateToSettings) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.ic_setting),
                    contentDescription = stringResource(R.string.settings),
                    tint = Theme.colors.textPrimary
                )
            }
        }
        IngredientText(
            modifier = Modifier.padding(vertical = 24.dp),
            title = stringResource(R.string.add_new_user)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                InputTextField(
                    value = uiState.name,
                    onValueChange = onNameChanged,
                    textLabel = stringResource(R.string.name),
                    textPlaceholder = stringResource(R.string.name),
                    isError = uiState.nameError != null,
                    isEnable = !uiState.isLoading,
                    supportingText = uiState.nameError,
                    leadingIcon = {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.ic_person),
                            tint = Theme.colors.blueAccent,
                            contentDescription = null
                        )
                    })
                InputTextField(
                    value = uiState.age,
                    onValueChange = onAgeChanged,
                    textLabel = stringResource(R.string.age),
                    textPlaceholder = stringResource(R.string.age),
                    isError = uiState.ageError != null,
                    isEnable = !uiState.isLoading,
                    supportingText = uiState.ageError,
                    leadingIcon = {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.ic_age),
                            tint = Theme.colors.blueAccent,
                            contentDescription = null
                        )
                    })
                InputTextField(
                    value = uiState.jobTitle,
                    onValueChange = onJobTitleChanged,
                    textLabel = stringResource(R.string.job_title),
                    textPlaceholder = stringResource(R.string.job_title),
                    isError = uiState.jobTitleError != null,
                    isEnable = !uiState.isLoading,
                    supportingText = uiState.jobTitleError,
                    leadingIcon = {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.ic_job),
                            tint = Theme.colors.blueAccent,
                            contentDescription = null
                        )
                    })

                Text(
                    text = stringResource(R.string.gender),
                    style = Theme.textStyle.title.small,
                    color = Theme.colors.textPrimary,
                    modifier = Modifier.padding(top = 8.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    GenderOption(
                        text = stringResource(R.string.male),
                        selected = uiState.gender == Gender.Male.name,
                        onClick = { onGenderSelected(Gender.Male.name) },
                        enabled = !uiState.isLoading
                    )
                    GenderOption(
                        text = stringResource(R.string.female),
                        selected = uiState.gender == Gender.Female.name,
                        onClick = { onGenderSelected(Gender.Female.name) },
                        enabled = !uiState.isLoading
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onSaveUser,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            enabled = !uiState.isLoading,
            shape = RoundedCornerShape(12.dp)
        ) {
            when {
                uiState.isLoading -> LoadingIcon(
                    modifier = Modifier.size(30.dp),
                    color = Theme.colors.blueAccent
                )

                else -> {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        modifier = Modifier.padding(end = 8.dp),
                        tint = Theme.colors.buttonPrimaryContent
                    )
                    Text(
                        stringResource(R.string.save_user),
                        style = Theme.textStyle.title.medium,
                        color = Theme.colors.buttonPrimaryContent
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedButton(
            onClick = onNavigateToDisplay,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            enabled = !uiState.isLoading,
            border = BorderStroke(
                width = 2.dp, color = if (!uiState.isLoading) Theme.colors.outlinedButtonBorder
                else Theme.colors.outlinedButtonBorderDisabled
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                stringResource(R.string.view_all_users),
                style = Theme.textStyle.title.medium,
                color = if (!uiState.isLoading) Theme.colors.buttonSecondaryContent
                else Theme.colors.buttonDisabledContent
            )
        }

        AnimatedVisibility(
            visible = uiState.isSaved,
            enter = scaleIn() + fadeIn(),
            exit = scaleOut() + fadeOut()
        ) {
            Box(
                modifier = Modifier
                    .padding(vertical = 16.dp)
                    .fillMaxWidth()
                    .background(Theme.colors.success.copy(alpha = 0.1f)),

                ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = Theme.colors.success
                    )
                    Text(
                        text = stringResource(R.string.user_save_successfully),
                        modifier = Modifier.padding(start = 8.dp),
                        color = Theme.colors.success,
                        style = Theme.textStyle.body.medium
                    )
                }
            }
        }

        SnackbarHost(
            modifier = Modifier.padding(16.dp),
            errorMessage = uiState.errorMessage,
            onDismissErrorMessage = onDismissErrorMessage,
        )
    }
}

@Preview(name = "inputScreen", showBackground = true)
@Composable
private fun InputScreenPreview() {
    UserVaultTheme(isDarkTheme = false) {
        InputScreen(onNavigateToDisplay = {}, onNavigateToSettings = {})
    }
}

@Preview(name = "inputScreen", showBackground = true)
@Composable
private fun InputScreenLoadingPreview() {
    UserVaultTheme(isDarkTheme = false) {
        InputContent(
            uiState = InputUiState(isLoading = true),
            onNameChanged = { },
            onAgeChanged = { },
            onJobTitleChanged = { },
            onGenderSelected = { },
            onSaveUser = { },
            onNavigateToDisplay = { },
            onDismissErrorMessage = { },
            onDismissSuccessMessage = { },
            onNavigateToSettings = {}
        )
    }
}

@Preview(name = "inputScreen", showBackground = true)
@Composable
private fun InputScreenDarkPreview() {
    UserVaultTheme(isDarkTheme = true) {
        InputScreen(onNavigateToDisplay = {}, onNavigateToSettings = {})
    }
}

