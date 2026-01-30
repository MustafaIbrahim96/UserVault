package com.mustafa.uservault.domain.usecase

import com.mustafa.uservault.domain.repository.SettingsRepository
import javax.inject.Inject

class SaveDarkModeUseCase @Inject constructor(
    private val repository: SettingsRepository
) {
    suspend operator fun invoke(enabled: Boolean) {
        repository.saveDarkMode(enabled)
    }
}