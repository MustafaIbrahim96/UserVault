package com.mustafa.uservault.domain.repository

import com.mustafa.uservault.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    suspend fun saveUser(user: User)
    suspend fun getAllUsers(): Flow<List<User>>
}