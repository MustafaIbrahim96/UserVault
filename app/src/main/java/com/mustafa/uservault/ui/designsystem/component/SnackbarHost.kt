package com.mustafa.uservault.ui.designsystem.component

import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier

@Composable
fun SnackbarHost(
    modifier: Modifier = Modifier,
    errorMessage: String?,
    onDismissErrorMessage: () -> Unit,
){
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(errorMessage) {
        errorMessage?.let { message ->
            snackbarHostState.showSnackbar(message)
            onDismissErrorMessage.invoke()
        }
    }
    SnackbarHost(
        hostState = snackbarHostState, modifier = modifier
    )
}