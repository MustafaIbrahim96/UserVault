package com.mustafa.uservault.data.datasource

import com.google.common.truth.Truth.assertThat
import com.mustafa.uservault.data.dao.UserDao
import com.mustafa.uservault.data.entity.UserEntity
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever


@ExtendWith(MockitoExtension::class)
class UserLocalDataSourceImplTest {

    @Mock
    private lateinit var userDao: UserDao
    private lateinit var userLocalDataSource: UserLocalDataSourceImpl

    @BeforeEach
    fun setup() {
        userLocalDataSource = UserLocalDataSourceImpl(userDao)
    }

    @Test
    fun `saveUser should call userDao insertUser`() = runTest {
        // Given
        val userEntity = UserEntity(
            id = 1,
            name = "Ahmed mostafa",
            age = 30,
            jobTitle = "Software Engineer",
            gender = "Male"
        )

        // When
        userLocalDataSource.saveUser(userEntity)

        // Then
        verify(userDao).insertUser(userEntity)
    }

    @Test
    fun `getAllUsers should return flow from userDao`() = runTest {
        // Given
        val usersList = listOf(
            UserEntity(
                id = 1,
                name = "fawzy hafez",
                age = 30,
                jobTitle = "Software Engineer",
                gender = "Male"
            ), UserEntity(
                id = 1,
                name = "Ahmed mostafa",
                age = 30,
                jobTitle = "Software Engineer",
                gender = "Male"
            )
        )
        val usersFlow = flowOf(usersList)
        whenever(userDao.getAllUsers()).thenReturn(usersFlow)

        // When
        val result = userLocalDataSource.getAllUsers().first()

        // Then
        verify(userDao).getAllUsers()
        assertThat(result).isEqualTo(usersList)
        assertThat(result).hasSize(2)
    }

    @Test
    fun `getAllUsers should return empty list when no users exist`() = runTest {
        // Given
        val emptyFlow = flowOf(emptyList<UserEntity>())
        whenever(userDao.getAllUsers()).thenReturn(emptyFlow)

        // When
        val result = userLocalDataSource.getAllUsers().first()

        // Then
        verify(userDao).getAllUsers()
        assertThat(result).isEmpty()
    }

    @Test
    fun `getAllUsers should return flow with single user`() = runTest {
        // Given
        val singleUser = listOf(
            UserEntity(
                id = 1,
                name = "Ahmed mostafa",
                age = 30,
                jobTitle = "Software Engineer",
                gender = "Male"
            )
        )
        val singleUserFlow = flowOf(singleUser)
        whenever(userDao.getAllUsers()).thenReturn(singleUserFlow)

        // When
        val result = userLocalDataSource.getAllUsers().first()

        // Then
        assertThat(result).hasSize(1)
        assertThat(result[0].name).isEqualTo("Ahmed mostafa")
        assertThat(result[0].jobTitle).isEqualTo("Software Engineer")
    }
}