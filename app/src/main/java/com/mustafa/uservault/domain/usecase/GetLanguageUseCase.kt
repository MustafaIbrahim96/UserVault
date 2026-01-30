package com.mustafa.uservault.domain.usecase

import android.content.res.Resources
import android.os.Build
import com.mustafa.uservault.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetLanguageUseCase @Inject constructor(
    private val settingsRepository: SettingsRepository
) {
    operator fun invoke(): Flow<String> {
        return settingsRepository.getLanguageCode().map { languageCode ->
            languageCode ?: getSystemLanguage()
        }
    }

    private fun getSystemLanguage(): String {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            Resources.getSystem().configuration.locales[0].language
        } else {
            @Suppress("DEPRECATION")
            Resources.getSystem().configuration.locale.language
        }
    }
}