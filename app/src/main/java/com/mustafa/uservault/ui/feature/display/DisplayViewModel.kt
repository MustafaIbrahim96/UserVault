package com.mustafa.uservault.ui.feature.display

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mustafa.uservault.domain.usecase.GetAllUsersUseCase
import com.mustafa.uservault.ui.mapper.toUiModelList
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DisplayViewModel @Inject constructor(
    private val getAllUsersUseCase: GetAllUsersUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(DisplayUiState())
    val uiState: StateFlow<DisplayUiState> = _uiState.asStateFlow()

    init {
        loadUsers()
    }

    private fun loadUsers() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            getAllUsersUseCase()
                .catch { exception ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = "Failed to load users: ${exception.message}"
                        )
                    }
                }
                .collect { domainUsers ->
                    _uiState.update {
                        it.copy(
                            users = domainUsers.toUiModelList(),
                            isLoading = false,
                            errorMessage = null
                        )
                    }
                }
        }
    }

    fun dismissErrorMessage() {
        _uiState.update { it.copy(errorMessage = null) }
    }
}
