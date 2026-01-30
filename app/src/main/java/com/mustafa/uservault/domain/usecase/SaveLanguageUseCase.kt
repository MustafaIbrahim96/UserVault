package com.mustafa.uservault.domain.usecase

import com.mustafa.uservault.domain.repository.SettingsRepository
import javax.inject.Inject

class SaveLanguageUseCase @Inject constructor(
    private val settingsRepository: SettingsRepository
) {
    suspend operator fun invoke(languageCode: String) {
        settingsRepository.saveLanguage(languageCode)
    }
}