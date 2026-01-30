package com.mustafa.uservault.ui.feature.theme

import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mustafa.uservault.domain.model.Language
import com.mustafa.uservault.domain.usecase.GetDarkModeUseCase
import com.mustafa.uservault.domain.usecase.GetLanguageUseCase
import com.mustafa.uservault.domain.usecase.SaveDarkModeUseCase
import com.mustafa.uservault.domain.usecase.SaveLanguageUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val getDarkModeUseCase: GetDarkModeUseCase,
    private val saveDarkModeUseCase: SaveDarkModeUseCase,
    private val getLanguageUseCase: GetLanguageUseCase,
    private val saveLanguageUseCase: SaveLanguageUseCase
) : ViewModel() {

    val isDarkMode: StateFlow<Boolean> = getDarkModeUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = false
        )

    val currentLanguage: StateFlow<Language> = getLanguageUseCase()
        .map { Language.fromCode(it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = Language.ENGLISH
        )

    fun toggleDarkMode() {
        viewModelScope.launch {
            val newMode = !isDarkMode.value
            saveDarkModeUseCase(newMode)
            applyDarkMode(newMode)
        }
    }

    fun changeLanguage(language: Language) {
        viewModelScope.launch {
            saveLanguageUseCase(language.code)
            applyLanguage(language.code)
        }
    }

    private fun applyDarkMode(isDarkMode: Boolean) {
        val mode = if (isDarkMode) {
            AppCompatDelegate.MODE_NIGHT_YES
        } else {
            AppCompatDelegate.MODE_NIGHT_NO
        }
        AppCompatDelegate.setDefaultNightMode(mode)
    }

    private fun applyLanguage(languageCode: String) {
        val localeList = LocaleListCompat.forLanguageTags(languageCode)
        AppCompatDelegate.setApplicationLocales(localeList)
    }
}