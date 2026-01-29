package com.mustafa.uservault.data.datasource

import com.mustafa.uservault.data.entity.UserEntity
import kotlinx.coroutines.flow.Flow


interface UserLocalDataSource {
    suspend fun saveUser(user: UserEntity)
    fun getAllUsers(): Flow<List<UserEntity>>
}