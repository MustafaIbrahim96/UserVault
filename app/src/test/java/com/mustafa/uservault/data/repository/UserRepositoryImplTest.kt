package com.mustafa.uservault.data.repository

import com.google.common.truth.Truth.assertThat
import com.mustafa.uservault.data.datasource.UserLocalDataSource
import com.mustafa.uservault.data.entity.UserEntity
import com.mustafa.uservault.domain.model.User
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.argumentCaptor
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

@ExtendWith(MockitoExtension::class)
class UserRepositoryImplTest {

    @Mock
    private lateinit var localDataSource: UserLocalDataSource

    private lateinit var userRepository: UserRepositoryImpl

    @BeforeEach
    fun setup() {
        userRepository = UserRepositoryImpl(localDataSource)
    }

    @Test
    fun `saveUser should convert domain model to entity and save via localDataSource`() = runTest {
        // Given
        val user = User(
            id = 1,
            name = "Ahmed Mostafa",
            age = 30,
            jobTitle = "Software Engineer",
            gender = "Male"
        )

        // When
        userRepository.saveUser(user)

        // Then
        val entityCaptor = argumentCaptor<UserEntity>()
        verify(localDataSource).saveUser(entityCaptor.capture())

        val capturedEntity = entityCaptor.firstValue
        assertThat(capturedEntity.id).isEqualTo(user.id)
        assertThat(capturedEntity.name).isEqualTo(user.name)
        assertThat(capturedEntity.age).isEqualTo(user.age)
        assertThat(capturedEntity.jobTitle).isEqualTo(user.jobTitle)
        assertThat(capturedEntity.gender).isEqualTo(user.gender)
    }

    @Test
    fun `getAllUsers should return flow of domain models converted from entities`() = runTest {
        // Given
        val entities = listOf(
            UserEntity(
                id = 1,
                name = "Ahmed Mostafa",
                age = 30,
                jobTitle = "Software Engineer",
                gender = "Male"
            ),
            UserEntity(
                id = 2,
                name = "Fawzy Hafez",
                age = 28,
                jobTitle = "Product Manager",
                gender = "Male"
            )
        )
        whenever(localDataSource.getAllUsers()).thenReturn(flowOf(entities))

        // When
        val result = userRepository.getAllUsers().first()

        // Then
        verify(localDataSource).getAllUsers()
        assertThat(result).hasSize(2)

        assertThat(result[0].id).isEqualTo(entities[0].id)
        assertThat(result[0].name).isEqualTo(entities[0].name)
        assertThat(result[0].age).isEqualTo(entities[0].age)
        assertThat(result[0].jobTitle).isEqualTo(entities[0].jobTitle)
        assertThat(result[0].gender).isEqualTo(entities[0].gender)

        assertThat(result[1].id).isEqualTo(entities[1].id)
        assertThat(result[1].name).isEqualTo(entities[1].name)
        assertThat(result[1].age).isEqualTo(entities[1].age)
        assertThat(result[1].jobTitle).isEqualTo(entities[1].jobTitle)
        assertThat(result[1].gender).isEqualTo(entities[1].gender)
    }

    @Test
    fun `getAllUsers should return empty list when no users exist`() = runTest {
        // Given
        whenever(localDataSource.getAllUsers()).thenReturn(flowOf(emptyList()))

        // When
        val result = userRepository.getAllUsers().first()

        // Then
        verify(localDataSource).getAllUsers()
        assertThat(result).isEmpty()
    }

    @Test
    fun `getAllUsers should return flow with single user`() = runTest {
        // Given
        val entity = UserEntity(
            id = 1,
            name = "Ahmed Mostafa",
            age = 30,
            jobTitle = "Software Engineer",
            gender = "Male"
        )
        whenever(localDataSource.getAllUsers()).thenReturn(flowOf(listOf(entity)))

        // When
        val result = userRepository.getAllUsers().first()

        // Then
        verify(localDataSource).getAllUsers()
        assertThat(result).hasSize(1)
        assertThat(result[0].id).isEqualTo(entity.id)
        assertThat(result[0].name).isEqualTo(entity.name)
    }

    @Test
    fun `saveUser should handle user with zero age`() = runTest {
        // Given
        val user = User(
            id = 5,
            name = "Test User",
            age = 0,
            jobTitle = "Intern",
            gender = "Female"
        )

        // When
        userRepository.saveUser(user)

        // Then
        val entityCaptor = argumentCaptor<UserEntity>()
        verify(localDataSource).saveUser(entityCaptor.capture())

        assertThat(entityCaptor.firstValue.age).isEqualTo(0)
    }

    @Test
    fun `saveUser should handle user with empty strings`() = runTest {
        // Given
        val user = User(
            id = 6,
            name = "",
            age = 25,
            jobTitle = "",
            gender = ""
        )

        // When
        userRepository.saveUser(user)

        // Then
        val entityCaptor = argumentCaptor<UserEntity>()
        verify(localDataSource).saveUser(entityCaptor.capture())

        assertThat(entityCaptor.firstValue.name).isEmpty()
        assertThat(entityCaptor.firstValue.jobTitle).isEmpty()
        assertThat(entityCaptor.firstValue.gender).isEmpty()
    }

    @Test
    fun `getAllUsers flow should emit multiple values when dataSource emits multiple times`() = runTest {
        // Given
        val firstEmission = listOf(
            UserEntity(1, "User 1", 25, "Job 1", "Male")
        )
        val secondEmission = listOf(
            UserEntity(1, "User 1", 25, "Job 1", "Male"),
            UserEntity(2, "User 2", 30, "Job 2", "Female")
        )

        whenever(localDataSource.getAllUsers())
            .thenReturn(flowOf(firstEmission, secondEmission))

        // When
        val results = mutableListOf<List<User>>()
        userRepository.getAllUsers().collect { results.add(it) }

        // Then
        verify(localDataSource).getAllUsers()
        assertThat(results).hasSize(2)
        assertThat(results[0]).hasSize(1)
        assertThat(results[1]).hasSize(2)
    }

    @Test
    fun `saveUser should preserve all user properties during conversion`() = runTest {
        // Given
        val user = User(
            id = 999,
            name = "John Doe With Long Name",
            age = 99,
            jobTitle = "Chief Technology Officer",
            gender = "Male"
        )

        // When
        userRepository.saveUser(user)

        // Then
        val entityCaptor = argumentCaptor<UserEntity>()
        verify(localDataSource).saveUser(entityCaptor.capture())
        val captured = entityCaptor.firstValue
        assertThat(captured.id).isEqualTo(999)
        assertThat(captured.name).isEqualTo("John Doe With Long Name")
        assertThat(captured.age).isEqualTo(99)
        assertThat(captured.jobTitle).isEqualTo("Chief Technology Officer")
        assertThat(captured.gender).isEqualTo("Male")
    }
}