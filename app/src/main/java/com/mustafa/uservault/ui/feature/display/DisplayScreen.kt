package com.mustafa.uservault.ui.feature.display

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mustafa.uservault.R
import com.mustafa.uservault.ui.designsystem.component.BackButton
import com.mustafa.uservault.ui.designsystem.component.Icon
import com.mustafa.uservault.ui.designsystem.component.IngredientText
import com.mustafa.uservault.ui.designsystem.component.LoadingIcon
import com.mustafa.uservault.ui.designsystem.component.SnackbarHost
import com.mustafa.uservault.ui.designsystem.component.Text
import com.mustafa.uservault.ui.designsystem.theme.Theme
import com.mustafa.uservault.ui.designsystem.theme.UserVaultTheme
import com.mustafa.uservault.ui.feature.display.component.UserCard

@Composable
fun DisplayScreen(
    onNavigateBack: () -> Unit,
    viewModel: DisplayViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    DisplayContent(
        uiState = uiState,
        onDismissErrorMessage = viewModel::dismissErrorMessage,
        onNavigateBack = onNavigateBack
    )
}

@Composable
fun DisplayContent(
    uiState: DisplayUiState,
    onDismissErrorMessage: () -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Theme.colors.background)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BackButton(onNavigateBack = onNavigateBack)

            Spacer(modifier = Modifier.width(8.dp))

            IngredientText(modifier = Modifier.weight(1f), title = "All Users")
        }

        Spacer(modifier = Modifier.height(8.dp))

        when {
            uiState.isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    LoadingIcon(modifier = Modifier.size(56.dp), color = Theme.colors.blueAccent)
                }
            }

            uiState.isEmpty -> {
                EmptyState()
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    items(
                        items = uiState.users,
                        key = { user -> user.id }
                    ) { user ->
                        UserCard(user = user)
                    }
                }
            }
        }
    }

    SnackbarHost(
        modifier = Modifier.padding(16.dp),
        errorMessage = uiState.errorMessage,
        onDismissErrorMessage = onDismissErrorMessage,
    )

}

@Composable
fun EmptyState(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(120.dp)
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Theme.colors.oceanBlue.copy(alpha = 0.1f),
                            Theme.colors.tealBlue.copy(alpha = 0.1f)
                        )
                    ),
                    shape = RoundedCornerShape(60.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.ic_person),
                contentDescription = null,
                tint = Theme.colors.blueAccent.copy(alpha = 0.5f),
                modifier = Modifier.size(64.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "No Users Yet",
            style = Theme.textStyle.headline.medium,
            color = Theme.colors.textPrimary
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Add your first user to get started",
            style = Theme.textStyle.body.medium,
            color = Theme.colors.textSecondary
        )
    }
}

@Preview(name = "Display Screen - Loading", showBackground = true)
@Composable
private fun DisplayScreenLoadingPreview() {
    UserVaultTheme {
        DisplayContent(
            uiState = DisplayUiState(isLoading = true),
            onDismissErrorMessage = {},
            onNavigateBack = {}
        )
    }
}

@Preview(name = "Display Screen - Empty", showBackground = true)
@Composable
private fun DisplayScreenEmptyPreview() {
    UserVaultTheme {
        DisplayContent(
            uiState = DisplayUiState(isEmpty = true),
            onDismissErrorMessage = {},
            onNavigateBack = {}
        )
    }
}


@Preview(name = "Display Screen - With Users", showBackground = true)
@Composable
private fun DisplayScreenWithUsersPreview() {
    val mockUsers = listOf(
        UserUiModel(1, "Ahmed Mohamed", 28, "Android Developer", "Male"),
        UserUiModel(2, "Sara Ahmed", 25, "UI/UX Designer", "Female"),
        UserUiModel(3, "Mohamed Ali", 30, "Backend Developer", "Male"),
        UserUiModel(4, "Nour Hassan", 27, "Product Manager", "Female"),
        UserUiModel(5, "Youssef Ibrahim", 32, "DevOps Engineer", "Male")
    )

    UserVaultTheme {
        DisplayContent(
            uiState = DisplayUiState(users = mockUsers),
            onDismissErrorMessage = {},
            onNavigateBack = {}
        )
    }
}


@Preview(name = "User Card", showBackground = true)
@Composable
private fun UserCardPreview() {
    UserVaultTheme {
        UserCard(
            user = UserUiModel(
                id = 1,
                name = "Ahmed Mohamed",
                age = 28,
                jobTitle = "Senior Android Developer",
                gender = "Male"
            )
        )
    }
}


@Preview(name = "User Card - Female", showBackground = true)
@Composable
private fun UserCardFemalePreview() {
    UserVaultTheme {
        UserCard(
            user = UserUiModel(
                id = 2,
                name = "Sara Ahmed",
                age = 25,
                jobTitle = "UI/UX Designer",
                gender = "Female"
            )
        )
    }
}


@Preview(name = "Empty State", showBackground = true)
@Composable
private fun EmptyStatePreview() {
    UserVaultTheme {
        EmptyState()
    }
}