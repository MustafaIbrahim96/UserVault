package com.mustafa.uservault.domain.usecase

import com.google.common.truth.Truth.assertThat
import com.mustafa.uservault.domain.model.User
import com.mustafa.uservault.domain.repository.UserRepository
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
class GetAllUsersUseCaseTest {

    @Mock
    private lateinit var userRepository: UserRepository

    private lateinit var getAllUsersUseCase: GetAllUsersUseCase

    @BeforeEach
    fun setup() {
        getAllUsersUseCase = GetAllUsersUseCase(userRepository)
    }

    @Test
    fun `invoke should return flow of users from repository`() = runTest {
        // Given
        val users = listOf(
            User(
                id = 1,
                name = "Ahmed Mostafa",
                age = 30,
                jobTitle = "Software Engineer",
                gender = "Male"
            ),
            User(
                id = 2,
                name = "Fawzy Hafez",
                age = 28,
                jobTitle = "Product Manager",
                gender = "Male"
            )
        )
        whenever(userRepository.getAllUsers()).thenReturn(flowOf(users))

        // When
        val result = getAllUsersUseCase().first()

        // Then
        verify(userRepository).getAllUsers()
        assertThat(result).isEqualTo(users)
        assertThat(result).hasSize(2)
    }

    @Test
    fun `invoke should return empty list when repository returns empty flow`() = runTest {
        // Given
        whenever(userRepository.getAllUsers()).thenReturn(flowOf(emptyList()))

        // When
        val result = getAllUsersUseCase().first()

        // Then
        verify(userRepository).getAllUsers()
        assertThat(result).isEmpty()
    }

    @Test
    fun `invoke should return flow with single user`() = runTest {
        // Given
        val user = User(
            id = 1,
            name = "Ahmed Mostafa",
            age = 30,
            jobTitle = "Software Engineer",
            gender = "Male"
        )
        whenever(userRepository.getAllUsers()).thenReturn(flowOf(listOf(user)))

        // When
        val result = getAllUsersUseCase().first()

        // Then
        verify(userRepository).getAllUsers()
        assertThat(result).hasSize(1)
        assertThat(result[0]).isEqualTo(user)
    }

    @Test
    fun `invoke should emit multiple values when repository emits multiple times`() = runTest {
        // Given
        val firstEmission = listOf(
            User(1, "User 1", 25, "Job 1", "Male")
        )
        val secondEmission = listOf(
            User(1, "User 1", 25, "Job 1", "Male"),
            User(2, "User 2", 30, "Job 2", "Female")
        )
        val thirdEmission = listOf(
            User(1, "User 1", 25, "Job 1", "Male"),
            User(2, "User 2", 30, "Job 2", "Female"),
            User(3, "User 3", 35, "Job 3", "Male")
        )

        whenever(userRepository.getAllUsers())
            .thenReturn(flowOf(firstEmission, secondEmission, thirdEmission))

        // When
        val results = getAllUsersUseCase().toList()

        // Then
        verify(userRepository).getAllUsers()
        assertThat(results).hasSize(3)
        assertThat(results[0]).hasSize(1)
        assertThat(results[1]).hasSize(2)
        assertThat(results[2]).hasSize(3)
    }

    @Test
    fun `invoke should preserve user properties from repository`() = runTest {
        // Given
        val user = User(
            id = 999,
            name = "John Doe",
            age = 45,
            jobTitle = "Senior Architect",
            gender = "Male"
        )
        whenever(userRepository.getAllUsers()).thenReturn(flowOf(listOf(user)))

        // When
        val result = getAllUsersUseCase().first()

        // Then
        val returnedUser = result[0]
        assertThat(returnedUser.id).isEqualTo(999)
        assertThat(returnedUser.name).isEqualTo("John Doe")
        assertThat(returnedUser.age).isEqualTo(45)
        assertThat(returnedUser.jobTitle).isEqualTo("Senior Architect")
        assertThat(returnedUser.gender).isEqualTo("Male")
    }

    @Test
    fun `invoke should return flow that can be collected multiple times`() = runTest {
        // Given
        val users = listOf(
            User(1, "User 1", 25, "Job 1", "Male"),
            User(2, "User 2", 30, "Job 2", "Female")
        )
        whenever(userRepository.getAllUsers()).thenReturn(flowOf(users))

        // When
        val flow = getAllUsersUseCase()
        val firstCollection = flow.first()
        val secondCollection = flow.first()

        // Then
        assertThat(firstCollection).isEqualTo(users)
        assertThat(secondCollection).isEqualTo(users)
        assertThat(firstCollection).isEqualTo(secondCollection)
    }

    @Test
    fun `invoke should handle large list of users`() = runTest {
        // Given
        val largeUserList = (1..100).map { id ->
            User(
                id = id,
                name = "User $id",
                age = 20 + (id % 50),
                jobTitle = "Job $id",
                gender = if (id % 2 == 0) "Male" else "Female"
            )
        }
        whenever(userRepository.getAllUsers()).thenReturn(flowOf(largeUserList))

        // When
        val result = getAllUsersUseCase().first()

        // Then
        verify(userRepository).getAllUsers()
        assertThat(result).hasSize(100)
        assertThat(result.first().id).isEqualTo(1)
        assertThat(result.last().id).isEqualTo(100)
    }
}