package com.mustafa.uservault.data.repository


import com.mustafa.uservault.data.resource.AppConfiguration
import com.mustafa.uservault.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SettingsRepositoryImpl @Inject constructor(
    private val appConfiguration: AppConfiguration,
) : SettingsRepository {

    override fun isDarkMode(): Flow<Boolean> =
        appConfiguration.isDarkMode()

    override suspend fun saveDarkMode(enabled: Boolean) {
        appConfiguration.saveDarkMode(enabled)
    }

    override fun getLanguageCode(): Flow<String?> =
        appConfiguration.getLanguageCodeFlow()

    override suspend fun saveLanguage(languageCode: String) {
        appConfiguration.saveLanguage(languageCode)
    }

}