package com.mustafa.uservault.ui.feature.display

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DisplayViewModel @Inject constructor(
) : ViewModel() {

    private val _uiState = MutableStateFlow(DisplayUiState())
    val uiState: StateFlow<DisplayUiState> = _uiState.asStateFlow()

    init {
        loadUsers()
    }

    fun loadUsers() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                val mockUsers = listOf(
                    UserUiModel(1, "Ahmed Mohamed", 28, "Android Developer", "Male"),
                    UserUiModel(2, "Sara Ahmed", 25, "UI/UX Designer", "Female"),
                    UserUiModel(3, "Mohamed Ali", 30, "Backend Developer", "Male"),
                    UserUiModel(4, "Nour Hassan", 27, "Product Manager", "Female"),
                    UserUiModel(5, "Youssef Ibrahim", 32, "DevOps Engineer", "Male"),
                    UserUiModel(6, "Youssef Ibrahim", 32, "DevOps Engineer", "Male"),
                    UserUiModel(7, "Youssef Ibrahim", 32, "DevOps Engineer", "Male"),
                    UserUiModel(8, "Youssef Ibrahim", 32, "DevOps Engineer", "Male"),
                    UserUiModel(9, "Youssef Ibrahim", 32, "DevOps Engineer", "Male"),
                    UserUiModel(10, "Youssef Ibrahim", 32, "DevOps Engineer", "Male"),
                )
                _uiState.update {
                    it.copy(
                        users = mockUsers,
                        isLoading = false,
                        isEmpty = mockUsers.isEmpty(),
                        errorMessage = null
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = e.message ?: "Error loading users",
                        isEmpty = false
                    )
                }
            }
        }
    }

    fun dismissErrorMessage() {
        _uiState.update { it.copy(errorMessage = null) }
    }
}
