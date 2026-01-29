package com.mustafa.uservault.ui.feature.input

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mustafa.uservault.domain.model.User
import com.mustafa.uservault.domain.usecase.SaveUserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class InputViewModel @Inject constructor(
    private val saveUserUseCase: SaveUserUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(InputUiState())
    val uiState: StateFlow<InputUiState> = _uiState.asStateFlow()

    fun onNameChanged(name: String) {
        _uiState.update { it.copy(name = name, nameError = null) }
    }

    fun onAgeChanged(age: String) {
        age.takeIf { it.isEmpty() || it.all { char -> char.isDigit() } }?.let {
            _uiState.update { state -> state.copy(age = it, ageError = null) }
        }
    }

    fun onJobTitleChanged(jobTitle: String) {
        _uiState.update { it.copy(jobTitle = jobTitle, jobTitleError = null) }
    }

    fun onGenderSelected(gender: String) {
        _uiState.update { it.copy(gender = gender) }
    }

    fun saveUser() {
        if (!validateInput()) return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val user = with(_uiState.value) {
                    User(
                        name = name,
                        age = age.toInt(),
                        jobTitle = jobTitle,
                        gender = gender
                    )
                }

                saveUserUseCase(user)

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        isSaved = true,
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Failed to save user: ${e.message}"
                    )
                }
            }
        }
    }

    private fun validateInput(): Boolean {
        return with(_uiState.value) {
            var isValid = true

            if (name.isBlank()) {
                _uiState.update { it.copy(nameError = "Name is required") }
                isValid = false
            }

            when {
                age.isBlank() -> {
                    _uiState.update { it.copy(ageError = "Age is required") }
                    isValid = false
                }

                age.toIntOrNull()?.let { it !in 1..150 } ?: true -> {
                    _uiState.update { it.copy(ageError = "Enter valid age (1-150)") }
                    isValid = false
                }
            }

            if (jobTitle.isBlank()) {
                _uiState.update { it.copy(jobTitleError = "Job title is required") }
                isValid = false
            }

            if (gender.isBlank()) {
                _uiState.update { it.copy(errorMessage = "Please select a gender") }
                isValid = false
            }

            isValid
        }
    }

    private fun clearForm() {
        _uiState.update { InputUiState() }
    }

    fun dismissSuccessMessage() {
        _uiState.update { it.copy(isSaved = false) }
        clearForm()
    }

    fun dismissErrorMessage() {
        _uiState.update { it.copy(errorMessage = null) }
    }
}