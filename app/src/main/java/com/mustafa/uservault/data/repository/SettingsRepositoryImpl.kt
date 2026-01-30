package com.mustafa.uservault.data.repository


import android.content.res.Configuration
import android.content.res.Resources
import com.mustafa.uservault.data.local.DataStorePreferences
import com.mustafa.uservault.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class SettingsRepositoryImpl @Inject constructor(
    private val dataStorePreferences: DataStorePreferences,
) : SettingsRepository {

    override fun isDarkMode(): Flow<Boolean> =
        dataStorePreferences.readBooleanFlow(DARK_MODE_KEY)
            .map { savedMode ->
                savedMode ?: isSystemInDarkMode()
            }

    override suspend fun saveDarkMode(enabled: Boolean) {
        dataStorePreferences.writeBoolean(DARK_MODE_KEY, enabled)
    }

    private fun isSystemInDarkMode(): Boolean {
        val currentNightMode =
            Resources.getSystem().configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
        return currentNightMode == Configuration.UI_MODE_NIGHT_YES
    }

    companion object {
        private const val DARK_MODE_KEY = "dark_mode"
    }
}