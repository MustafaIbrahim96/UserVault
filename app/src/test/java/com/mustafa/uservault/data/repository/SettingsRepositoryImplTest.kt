package com.mustafa.uservault.data.repository

import com.google.common.truth.Truth.assertThat
import com.mustafa.uservault.data.resource.AppConfiguration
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
class SettingsRepositoryImplTest {

    @Mock
    private lateinit var appConfiguration: AppConfiguration

    private lateinit var settingsRepository: SettingsRepositoryImpl

    @BeforeEach
    fun setup() {
        settingsRepository = SettingsRepositoryImpl(appConfiguration)
    }

    @Test
    fun `isDarkMode should return saved dark mode value when exists`() = runTest {
        // Given
        val savedDarkMode = true
        whenever(appConfiguration.isDarkMode())
            .thenReturn(flowOf(savedDarkMode))

        // When
        val result = settingsRepository.isDarkMode().first()

        // Then
        verify(appConfiguration).isDarkMode()
        assertThat(result).isTrue()
    }

    @Test
    fun `isDarkMode should return false when saved value is false`() = runTest {
        // Given
        val savedDarkMode = false
        whenever(appConfiguration.isDarkMode())
            .thenReturn(flowOf(savedDarkMode))

        // When
        val result = settingsRepository.isDarkMode().first()

        // Then
        verify(appConfiguration).isDarkMode()
        assertThat(result).isFalse()
    }

    @Test
    fun `isDarkMode should delegate to appConfiguration`() = runTest {
        // Given
        whenever(appConfiguration.isDarkMode())
            .thenReturn(flowOf(true))

        // When
        val result = settingsRepository.isDarkMode().first()

        // Then
        verify(appConfiguration).isDarkMode()
        assertThat(result).isTrue()
    }

    @Test
    fun `saveDarkMode should call appConfiguration saveDarkMode with true`() = runTest {
        // Given
        val darkModeEnabled = true

        // When
        settingsRepository.saveDarkMode(darkModeEnabled)

        // Then
        verify(appConfiguration).saveDarkMode(darkModeEnabled)
    }

    @Test
    fun `saveDarkMode should call appConfiguration saveDarkMode with false`() = runTest {
        // Given
        val darkModeEnabled = false

        // When
        settingsRepository.saveDarkMode(darkModeEnabled)

        // Then
        verify(appConfiguration).saveDarkMode(darkModeEnabled)
    }

    @Test
    fun `isDarkMode flow should emit multiple values when appConfiguration emits multiple values`() =
        runTest {
            // Given
            whenever(appConfiguration.isDarkMode())
                .thenReturn(flowOf(true, false, true))

            // When
            val results = mutableListOf<Boolean>()
            settingsRepository.isDarkMode().collect { results.add(it) }

            // Then
            assertThat(results).hasSize(3)
            assertThat(results[0]).isTrue()
            assertThat(results[1]).isFalse()
            assertThat(results[2]).isTrue()
        }
}