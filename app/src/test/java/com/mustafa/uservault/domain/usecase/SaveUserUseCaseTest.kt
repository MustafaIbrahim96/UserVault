package com.mustafa.uservault.domain.usecase

import com.mustafa.uservault.domain.model.User
import com.mustafa.uservault.domain.repository.UserRepository
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.argumentCaptor
import org.mockito.kotlin.verify
import org.mockito.kotlin.verifyNoMoreInteractions
import com.google.common.truth.Truth.assertThat

@ExtendWith(MockitoExtension::class)
class SaveUserUseCaseTest {

    @Mock
    private lateinit var userRepository: UserRepository

    private lateinit var saveUserUseCase: SaveUserUseCase

    @BeforeEach
    fun setup() {
        saveUserUseCase = SaveUserUseCase(userRepository)
    }

    @Test
    fun `invoke should call repository saveUser with user`() = runTest {
        // Given
        val user = User(
            id = 1,
            name = "Ahmed Mostafa",
            age = 30,
            jobTitle = "Software Engineer",
            gender = "Male"
        )

        // When
        saveUserUseCase(user)

        // Then
        verify(userRepository).saveUser(user)
        verifyNoMoreInteractions(userRepository)
    }

    @Test
    fun `invoke should preserve all user properties when calling repository`() = runTest {
        // Given
        val user = User(
            id = 999,
            name = "John Doe",
            age = 45,
            jobTitle = "Senior Architect",
            gender = "Male"
        )

        // When
        saveUserUseCase.invoke(user)

        // Then
        val userCaptor = argumentCaptor<User>()
        verify(userRepository).saveUser(userCaptor.capture())
        val capturedUser = userCaptor.firstValue
        assertThat(capturedUser.id).isEqualTo(999)
        assertThat(capturedUser.name).isEqualTo("John Doe")
        assertThat(capturedUser.age).isEqualTo(45)
        assertThat(capturedUser.jobTitle).isEqualTo("Senior Architect")
        assertThat(capturedUser.gender).isEqualTo("Male")
    }

    @Test
    fun `invoke should handle user with zero age`() = runTest {
        // Given
        val user = User(
            id = 5,
            name = "Test User",
            age = 0,
            jobTitle = "Intern",
            gender = "Female"
        )

        // When
        saveUserUseCase(user)

        // Then
        val userCaptor = argumentCaptor<User>()
        verify(userRepository).saveUser(userCaptor.capture())
        assertThat(userCaptor.firstValue.age).isEqualTo(0)
    }

    @Test
    fun `invoke should handle user with empty strings`() = runTest {
        // Given
        val user = User(
            id = 6,
            name = "",
            age = 25,
            jobTitle = "",
            gender = ""
        )

        // When
        saveUserUseCase(user)

        // Then
        val userCaptor = argumentCaptor<User>()
        verify(userRepository).saveUser(userCaptor.capture())
        assertThat(userCaptor.firstValue.name).isEmpty()
        assertThat(userCaptor.firstValue.jobTitle).isEmpty()
        assertThat(userCaptor.firstValue.gender).isEmpty()
    }

    @Test
    fun `invoke should handle multiple consecutive calls with different users`() = runTest {
        // Given
        val user1 = User(1, "User 1", 25, "Job 1", "Male")
        val user2 = User(2, "User 2", 30, "Job 2", "Female")
        val user3 = User(3, "User 3", 35, "Job 3", "Male")

        // When
        saveUserUseCase(user1)
        saveUserUseCase(user2)
        saveUserUseCase(user3)

        // Then
        verify(userRepository).saveUser(user1)
        verify(userRepository).saveUser(user2)
        verify(userRepository).saveUser(user3)
    }

    @Test
    fun `invoke should handle saving same user multiple times`() = runTest {
        // Given
        val user = User(
            id = 1,
            name = "Ahmed Mostafa",
            age = 30,
            jobTitle = "Software Engineer",
            gender = "Male"
        )

        // When
        saveUserUseCase(user)
        saveUserUseCase(user)
        saveUserUseCase(user)

        // Then
        verify(userRepository, org.mockito.kotlin.times(3)).saveUser(user)
    }

    @Test
    fun `invoke should delegate to repository without modification`() = runTest {
        // Given
        val user = User(
            id = 100,
            name = "Test User",
            age = 50,
            jobTitle = "Manager",
            gender = "Male"
        )

        // When
        saveUserUseCase(user)

        // Then
        val userCaptor = argumentCaptor<User>()
        verify(userRepository).saveUser(userCaptor.capture())
        assertThat(userCaptor.firstValue).isSameInstanceAs(user)
    }

    @Test
    fun `invoke should handle user with very long name`() = runTest {
        // Given
        val longName = "A".repeat(1000)
        val user = User(
            id = 7,
            name = longName,
            age = 28,
            jobTitle = "Developer",
            gender = "Male"
        )

        // When
        saveUserUseCase(user)

        // Then
        val userCaptor = argumentCaptor<User>()
        verify(userRepository).saveUser(userCaptor.capture())
        assertThat(userCaptor.firstValue.name).hasLength(1000)
        assertThat(userCaptor.firstValue.name).isEqualTo(longName)
    }

    @Test
    fun `invoke should handle user with special characters in fields`() = runTest {
        // Given
        val user = User(
            id = 8,
            name = "O'Neill-Smith",
            age = 32,
            jobTitle = "Software Engineer & Architect",
            gender = "Non-binary"
        )

        // When
        saveUserUseCase(user)

        // Then
        val userCaptor = argumentCaptor<User>()
        verify(userRepository).saveUser(userCaptor.capture())
        assertThat(userCaptor.firstValue.name).isEqualTo("O'Neill-Smith")
        assertThat(userCaptor.firstValue.jobTitle).isEqualTo("Software Engineer & Architect")
        assertThat(userCaptor.firstValue.gender).isEqualTo("Non-binary")
    }

    @Test
    fun `invoke should handle user with maximum integer id`() = runTest {
        // Given
        val user = User(
            id = Int.MAX_VALUE,
            name = "Max ID User",
            age = 40,
            jobTitle = "CTO",
            gender = "Male"
        )

        // When
        saveUserUseCase(user)

        // Then
        val userCaptor = argumentCaptor<User>()
        verify(userRepository).saveUser(userCaptor.capture())
        assertThat(userCaptor.firstValue.id).isEqualTo(Int.MAX_VALUE)
    }
}