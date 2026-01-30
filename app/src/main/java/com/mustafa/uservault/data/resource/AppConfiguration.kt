package com.mustafa.uservault.data.resource

import android.content.res.Configuration
import android.content.res.Resources
import com.mustafa.uservault.data.local.DataStorePreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

interface AppConfiguration {

    suspend fun saveDarkMode(enabled: Boolean)
    fun isDarkMode(): Flow<Boolean>

    suspend fun saveLanguage(language: String)
    fun getLanguageCodeFlow(): Flow<String?>

}

class AppConfigurator @Inject constructor(
    private val dataStorePreferences: DataStorePreferences,
) : AppConfiguration {

    override suspend fun saveDarkMode(enabled: Boolean) {
        dataStorePreferences.writeBoolean(DARK_MODE_KEY, enabled)
    }

    override fun isDarkMode(): Flow<Boolean> =
        dataStorePreferences.readBooleanFlow(DARK_MODE_KEY)
            .map { savedMode ->
                savedMode ?: isSystemInDarkMode()
            }

    override suspend fun saveLanguage(language: String) {
        dataStorePreferences.writeString(LANGUAGE_KEY, language)
    }

    override fun getLanguageCodeFlow(): Flow<String?> =
        dataStorePreferences.readStringFlow(LANGUAGE_KEY)

    private fun isSystemInDarkMode(): Boolean {
        val currentNightMode =
            Resources.getSystem().configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
        return currentNightMode == Configuration.UI_MODE_NIGHT_YES
    }

    companion object Keys {
        const val DARK_MODE_KEY = "dark_mode"
        const val LANGUAGE_KEY = "language"
    }
}