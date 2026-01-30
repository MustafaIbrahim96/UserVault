package com.mustafa.uservault.data.repository

import android.content.res.Configuration
import android.content.res.Resources
import com.google.common.truth.Truth.assertThat
import com.mustafa.uservault.data.local.DataStorePreferences
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.Mock
import org.mockito.Mockito.mockStatic
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

@ExtendWith(MockitoExtension::class)
class SettingsRepositoryImplTest {

    @Mock
    private lateinit var dataStorePreferences: DataStorePreferences

    @Mock
    private lateinit var mockResources: Resources

    @Mock
    private lateinit var mockConfiguration: Configuration

    private lateinit var settingsRepository: SettingsRepositoryImpl

    @BeforeEach
    fun setup() {
        settingsRepository = SettingsRepositoryImpl(dataStorePreferences)
    }

    @Test
    fun `isDarkMode should return saved dark mode value when exists`() = runTest {
        // Given
        val savedDarkMode = true
        whenever(dataStorePreferences.readBooleanFlow("dark_mode"))
            .thenReturn(flowOf(savedDarkMode))

        // When
        val result = settingsRepository.isDarkMode().first()

        // Then
        verify(dataStorePreferences).readBooleanFlow("dark_mode")
        assertThat(result).isTrue()
    }

    @Test
    fun `isDarkMode should return false when saved value is false`() = runTest {
        // Given
        val savedDarkMode = false
        whenever(dataStorePreferences.readBooleanFlow("dark_mode"))
            .thenReturn(flowOf(savedDarkMode))

        // When
        val result = settingsRepository.isDarkMode().first()

        // Then
        verify(dataStorePreferences).readBooleanFlow("dark_mode")
        assertThat(result).isFalse()
    }

    @Test
    fun `isDarkMode should return system dark mode when no saved value exists and system is in dark mode`() =
        runTest {
            // Given
            whenever(dataStorePreferences.readBooleanFlow("dark_mode"))
                .thenReturn(flowOf(null))

            mockStatic(Resources::class.java).use { resourcesMock ->
                resourcesMock.`when`<Resources> { Resources.getSystem() }
                    .thenReturn(mockResources)
                whenever(mockResources.configuration).thenReturn(mockConfiguration)
                mockConfiguration.uiMode = Configuration.UI_MODE_NIGHT_YES

                // When
                val result = settingsRepository.isDarkMode().first()

                // Then
                verify(dataStorePreferences).readBooleanFlow("dark_mode")
                assertThat(result).isTrue()
            }
        }

    @Test
    fun `isDarkMode should return system light mode when no saved value exists and system is in light mode`() =
        runTest {
            // Given
            whenever(dataStorePreferences.readBooleanFlow("dark_mode"))
                .thenReturn(flowOf(null))

            mockStatic(Resources::class.java).use { resourcesMock ->
                resourcesMock.`when`<Resources> { Resources.getSystem() }
                    .thenReturn(mockResources)
                whenever(mockResources.configuration).thenReturn(mockConfiguration)
                mockConfiguration.uiMode = Configuration.UI_MODE_NIGHT_NO

                // When
                val result = settingsRepository.isDarkMode().first()

                // Then
                verify(dataStorePreferences).readBooleanFlow("dark_mode")
                assertThat(result).isFalse()
            }
        }

    @Test
    fun `saveDarkMode should call dataStore writeBoolean with true`() = runTest {
        // Given
        val darkModeEnabled = true

        // When
        settingsRepository.saveDarkMode(darkModeEnabled)

        // Then
        verify(dataStorePreferences).writeBoolean("dark_mode", darkModeEnabled)
    }

    @Test
    fun `saveDarkMode should call dataStore writeBoolean with false`() = runTest {
        // Given
        val darkModeEnabled = false

        // When
        settingsRepository.saveDarkMode(darkModeEnabled)

        // Then
        verify(dataStorePreferences).writeBoolean("dark_mode", darkModeEnabled)
    }

    @Test
    fun `isDarkMode flow should emit multiple values when dataStore emits multiple values`() =
        runTest {
            // Given
            whenever(dataStorePreferences.readBooleanFlow("dark_mode"))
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