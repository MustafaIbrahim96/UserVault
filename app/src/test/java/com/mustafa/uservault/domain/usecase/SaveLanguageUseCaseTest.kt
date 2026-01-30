package com.mustafa.uservault.domain.usecase

import com.mustafa.uservault.domain.repository.SettingsRepository
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.verify

@ExtendWith(MockitoExtension::class)
class SaveLanguageUseCaseTest {

    @Mock
    private lateinit var settingsRepository: SettingsRepository

    private lateinit var saveLanguageUseCase: SaveLanguageUseCase

    @BeforeEach
    fun setup() {
        saveLanguageUseCase = SaveLanguageUseCase(settingsRepository)
    }

    @Test
    fun `invoke should save language code to repository`() = runTest {
        // Given
        val languageCode = "ar"

        // When
        saveLanguageUseCase(languageCode)

        // Then
        verify(settingsRepository).saveLanguage(languageCode)
    }

    @Test
    fun `invoke should save english language code`() = runTest {
        // Given
        val languageCode = "en"

        // When
        saveLanguageUseCase(languageCode)

        // Then
        verify(settingsRepository).saveLanguage(languageCode)
    }
}