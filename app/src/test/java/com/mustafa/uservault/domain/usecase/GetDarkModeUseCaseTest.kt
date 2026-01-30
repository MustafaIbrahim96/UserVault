package com.mustafa.uservault.domain.usecase

import com.google.common.truth.Truth.assertThat
import com.mustafa.uservault.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

@ExtendWith(MockitoExtension::class)
class GetDarkModeUseCaseTest {

    @Mock
    private lateinit var settingsRepository: SettingsRepository

    private lateinit var getDarkModeUseCase: GetDarkModeUseCase

    @BeforeEach
    fun setup() {
        getDarkModeUseCase = GetDarkModeUseCase(settingsRepository)
    }

    @Test
    fun `invoke should return true when repository returns dark mode enabled`() = runTest {
        // Given
        whenever(settingsRepository.isDarkMode()).thenReturn(flowOf(true))

        // When
        val result = getDarkModeUseCase().first()

        // Then
        verify(settingsRepository).isDarkMode()
        assertThat(result).isTrue()
    }

    @Test
    fun `invoke should return false when repository returns dark mode disabled`() = runTest {
        // Given
        whenever(settingsRepository.isDarkMode()).thenReturn(flowOf(false))

        // When
        val result = getDarkModeUseCase().first()

        // Then
        verify(settingsRepository).isDarkMode()
        assertThat(result).isFalse()
    }

    @Test
    fun `invoke should emit multiple values when repository emits multiple times`() = runTest {
        // Given
        whenever(settingsRepository.isDarkMode())
            .thenReturn(flowOf(false, true, false, true))

        // When
        val results = getDarkModeUseCase().toList()

        // Then
        verify(settingsRepository).isDarkMode()
        assertThat(results).hasSize(4)
        assertThat(results[0]).isFalse()
        assertThat(results[1]).isTrue()
        assertThat(results[2]).isFalse()
        assertThat(results[3]).isTrue()
    }

    @Test
    fun `invoke should return flow that delegates to repository`() = runTest {
        // Given
        whenever(settingsRepository.isDarkMode()).thenReturn(flowOf(true))

        // When
        val flow = getDarkModeUseCase()
        val result = flow.first()

        // Then
        verify(settingsRepository).isDarkMode()
        assertThat(result).isTrue()
    }

    @Test
    fun `invoke should return flow that can be collected multiple times`() = runTest {
        // Given
        whenever(settingsRepository.isDarkMode()).thenReturn(flowOf(true))

        // When
        val flow = getDarkModeUseCase()
        val firstCollection = flow.first()
        val secondCollection = flow.first()

        // Then
        assertThat(firstCollection).isTrue()
        assertThat(secondCollection).isTrue()
        assertThat(firstCollection).isEqualTo(secondCollection)
    }

    @Test
    fun `invoke should handle rapid state changes`() = runTest {
        // Given
        val rapidChanges = List(10) { index -> index % 2 == 0 }
        whenever(settingsRepository.isDarkMode()).thenReturn(flowOf(*rapidChanges.toTypedArray()))

        // When
        val results = getDarkModeUseCase().toList()

        // Then
        verify(settingsRepository).isDarkMode()
        assertThat(results).hasSize(10)
        // Verify alternating pattern
        results.forEachIndexed { index, value ->
            assertThat(value).isEqualTo(index % 2 == 0)
        }
    }

    @Test
    fun `invoke should emit single true value`() = runTest {
        // Given
        whenever(settingsRepository.isDarkMode()).thenReturn(flowOf(true))

        // When
        val results = getDarkModeUseCase().toList()

        // Then
        verify(settingsRepository).isDarkMode()
        assertThat(results).hasSize(1)
        assertThat(results[0]).isTrue()
    }

    @Test
    fun `invoke should emit single false value`() = runTest {
        // Given
        whenever(settingsRepository.isDarkMode()).thenReturn(flowOf(false))

        // When
        val results = getDarkModeUseCase().toList()

        // Then
        verify(settingsRepository).isDarkMode()
        assertThat(results).hasSize(1)
        assertThat(results[0]).isFalse()
    }
}