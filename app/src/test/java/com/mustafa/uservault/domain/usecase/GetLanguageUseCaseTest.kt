package com.mustafa.uservault.domain.usecase

import com.google.common.truth.Truth.assertThat
import com.mustafa.uservault.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

@ExtendWith(MockitoExtension::class)
class GetLanguageUseCaseTest {

    @Mock
    private lateinit var settingsRepository: SettingsRepository

    private lateinit var getLanguageUseCase: GetLanguageUseCase

    @BeforeEach
    fun setup() {
        getLanguageUseCase = GetLanguageUseCase(settingsRepository)
    }

    @Test
    fun `invoke should return language code from repository`() = runTest {
        // Given
        val languageCode = "ar"
        whenever(settingsRepository.getLanguageCode())
            .thenReturn(flowOf(languageCode))

        // When
        val result = getLanguageUseCase().first()

        // Then
        verify(settingsRepository).getLanguageCode()
        assertThat(result).isEqualTo(languageCode)
    }

    @Test
    fun `invoke should return null when no language is saved`() = runTest {
        // Given
        whenever(settingsRepository.getLanguageCode())
            .thenReturn(flowOf(null))

        // When
        val result = getLanguageUseCase().first()

        // Then
        verify(settingsRepository).getLanguageCode()
        assertThat(result).isNull()
    }
}