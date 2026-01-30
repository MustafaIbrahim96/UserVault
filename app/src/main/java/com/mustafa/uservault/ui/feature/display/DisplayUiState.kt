package com.mustafa.uservault.ui.feature.display

import com.mustafa.uservault.ui.model.UserUiModel

data class DisplayUiState(
    val users: List<UserUiModel> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
){
    val isEmpty: Boolean
        get() = !isLoading && users.isEmpty()
}