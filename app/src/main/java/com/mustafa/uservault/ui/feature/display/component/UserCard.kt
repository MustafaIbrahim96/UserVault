package com.mustafa.uservault.ui.feature.display.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mustafa.uservault.R
import com.mustafa.uservault.ui.designsystem.component.Card
import com.mustafa.uservault.ui.designsystem.component.Icon
import com.mustafa.uservault.ui.designsystem.component.Text
import com.mustafa.uservault.ui.designsystem.theme.Theme
import com.mustafa.uservault.ui.designsystem.theme.UserVaultTheme
import com.mustafa.uservault.ui.feature.input.Gender
import com.mustafa.uservault.ui.model.UserUiModel

@Composable
fun UserCard(
    user: UserUiModel,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                Theme.colors.blueAccent.copy(alpha = 0.2f),
                                Theme.colors.oceanBlue.copy(alpha = 0.2f)
                            )
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.ic_person),
                    contentDescription = null,
                    tint = Theme.colors.blueAccent,
                    modifier = Modifier.size(32.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = user.name,
                    style = Theme.textStyle.title.medium,
                    color = Theme.colors.textPrimary
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.ic_job),
                        contentDescription = null,
                        tint = Theme.colors.blueAccent,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = user.jobTitle,
                        style = Theme.textStyle.body.small,
                        color = Theme.colors.textSecondary
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.ic_age),
                            contentDescription = null,
                            tint = Theme.colors.blueAccent,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "${user.age} ${stringResource(R.string.years)}",
                            style = Theme.textStyle.body.small,
                            color = Theme.colors.textSecondary
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(
                                if (user.gender == Gender.Male.name) R.drawable.ic_male
                                else if (user.gender == Gender.Female.name) R.drawable.ic_female
                                else R.drawable.ic_person
                            ),
                            contentDescription = null,
                            tint = Theme.colors.blueAccent,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = if (user.gender == Gender.Female.name) stringResource(R.string.female)
                            else  stringResource(R.string.male),
                            style = Theme.textStyle.body.small,
                            color = Theme.colors.textSecondary
                        )
                    }
                }
            }
        }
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
                age = "28",
                jobTitle = "Senior Android Developer",
                gender = Gender.Male.name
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
                age = "25",
                jobTitle = "UI/UX Designer",
                gender = Gender.Female.name
            )
        )
    }
}