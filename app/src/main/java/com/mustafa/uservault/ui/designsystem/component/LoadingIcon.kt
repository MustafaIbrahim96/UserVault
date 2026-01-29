package com.mustafa.uservault.ui.designsystem.component

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.mustafa.uservault.R
import com.mustafa.uservault.ui.designsystem.theme.Theme
import com.mustafa.uservault.ui.designsystem.theme.UserVaultTheme

@Composable
fun LoadingIcon(
    modifier: Modifier = Modifier,
    icon: Int = R.drawable.ic_loading,
    color: Color = Color.Unspecified
) {
    val infiniteTransition = rememberInfiniteTransition()
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        )
    )

    Icon(
        imageVector = ImageVector.vectorResource(icon),
        contentDescription = stringResource(R.string.loading),
        modifier = modifier.rotate(rotation),
        tint = color
    )
}

@Preview
@Composable
private fun AnimatedLoadingIconPreview() {
    UserVaultTheme() {
        LoadingIcon(color = Theme.colors.blueAccent)
    }
}