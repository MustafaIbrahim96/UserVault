package com.mustafa.uservault.domain.usecase

import com.mustafa.uservault.domain.repository.SettingsRepository
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.verify
import org.mockito.kotlin.verifyNoMoreInteractions

@ExtendWith(MockitoExtension::class)
class SaveDarkModeUseCaseTest {

    @Mock
    private lateinit var settingsRepository: SettingsRepository

    private lateinit var saveDarkModeUseCase: SaveDarkModeUseCase

    @BeforeEach
    fun setup() {
        saveDarkModeUseCase = SaveDarkModeUseCase(settingsRepository)
    }

    @Test
    fun `invoke should call repository saveDarkMode with true`() = runTest {
        // Given
        val enabled = true

        // When
        saveDarkModeUseCase(enabled)

        // Then
        verify(settingsRepository).saveDarkMode(true)
        verifyNoMoreInteractions(settingsRepository)
    }

    @Test
    fun `invoke should call repository saveDarkMode with false`() = runTest {
        // Given
        val enabled = false

        // When
        saveDarkModeUseCase(enabled)

        // Then
        verify(settingsRepository).saveDarkMode(false)
        verifyNoMoreInteractions(settingsRepository)
    }

    @Test
    fun `invoke should enable dark mode when called with true`() = runTest {
        // When
        saveDarkModeUseCase.invoke(true)

        // Then
        verify(settingsRepository).saveDarkMode(true)
    }

    @Test
    fun `invoke should disable dark mode when called with false`() = runTest {
        // When
        saveDarkModeUseCase.invoke(false)

        // Then
        verify(settingsRepository).saveDarkMode(false)
    }

    @Test
    fun `invoke should handle multiple consecutive calls with same value`() = runTest {
        // When
        saveDarkModeUseCase(true)
        saveDarkModeUseCase(true)
        saveDarkModeUseCase(true)

        // Then
        verify(settingsRepository, org.mockito.kotlin.times(3)).saveDarkMode(true)
    }

    @Test
    fun `invoke should handle multiple consecutive calls with different values`() = runTest {
        // When
        saveDarkModeUseCase(true)
        saveDarkModeUseCase(false)
        saveDarkModeUseCase(true)

        // Then
        val inOrder = org.mockito.kotlin.inOrder(settingsRepository)
        inOrder.verify(settingsRepository).saveDarkMode(true)
        inOrder.verify(settingsRepository).saveDarkMode(false)
        inOrder.verify(settingsRepository).saveDarkMode(true)
    }

    @Test
    fun `invoke should delegate to repository without modification`() = runTest {
        // Given
        val testValue = true

        // When
        saveDarkModeUseCase(testValue)

        // Then
        verify(settingsRepository).saveDarkMode(testValue)
    }

    @Test
    fun `invoke should handle toggling dark mode`() = runTest {
        // When
        saveDarkModeUseCase(false)
        saveDarkModeUseCase(true)
        saveDarkModeUseCase(false)

        // Then
        verify(settingsRepository, org.mockito.kotlin.times(2)).saveDarkMode(false)
        verify(settingsRepository, org.mockito.kotlin.times(1)).saveDarkMode(true)
    }
}