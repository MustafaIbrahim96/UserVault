package com.mustafa.uservault.ui.designsystem.component

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.mustafa.uservault.R
import com.mustafa.uservault.ui.designsystem.theme.Theme


@Composable
fun BackButton(onNavigateBack: () -> Unit) {
    IconButton(
        onClick = onNavigateBack,
        modifier = Modifier.size(40.dp)
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.ic_back),
            contentDescription = "Back",
            tint = Theme.colors.blueAccent,
            modifier = Modifier.size(24.dp)
        )
    }
}