package com.mustafa.uservault.ui.feature.display

data class DisplayUiState(
    val users: List<UserUiModel> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isEmpty: Boolean = false
)

data class UserUiModel(
    val id: Int,
    val name: String,
    val age: Int,
    val jobTitle: String,
    val gender: String
)