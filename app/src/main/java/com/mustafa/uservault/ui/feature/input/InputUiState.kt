package com.mustafa.uservault.ui.feature.input

data class InputUiState(
    val name: String = "",
    val age: String = "",
    val jobTitle: String = "",
    val gender: String = "",
    val nameError: String? = null,
    val ageError: String? = null,
    val jobTitleError: String? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isSaved: Boolean = false,
)

enum class Gender {
    Male, Female
}