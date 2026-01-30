package com.mustafa.uservault

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import com.mustafa.uservault.domain.usecase.GetDarkModeUseCase
import com.mustafa.uservault.domain.usecase.GetLanguageUseCase
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import javax.inject.Inject
@HiltAndroidApp
class UserVaultApp : Application() {

    @Inject
    lateinit var getDarkModeUseCase: GetDarkModeUseCase
    @Inject
    lateinit var getLanguageUseCase: GetLanguageUseCase

    override fun onCreate() {
        super.onCreate()
        applyDarkModeSetting()
        applyLanguageSetting()
    }

    private fun applyDarkModeSetting() {
        try {
            val isDarkMode = runBlocking {
                getDarkModeUseCase().first()
            }
            val mode = if (isDarkMode) {
                AppCompatDelegate.MODE_NIGHT_YES
            } else {
                AppCompatDelegate.MODE_NIGHT_NO
            }
            AppCompatDelegate.setDefaultNightMode(mode)
        } catch (e: Exception) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
        }
    }

    private fun applyLanguageSetting() {
        try {
            val languageCode = runBlocking {
                getLanguageUseCase().first()
            }
            languageCode?.let {
                val localeList = LocaleListCompat.forLanguageTags(it)
                AppCompatDelegate.setApplicationLocales(localeList)
            }
        } catch (e: Exception) {

        }
    }

}