package com.mustafa.uservault.domain.repository

import kotlinx.coroutines.flow.Flow

interface SettingsRepository {

    fun isDarkMode(): Flow<Boolean>
    suspend fun saveDarkMode(enabled: Boolean)

    fun getLanguageCode(): Flow<String?>
    suspend fun saveLanguage(languageCode: String)
}