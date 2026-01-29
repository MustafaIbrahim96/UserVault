package com.mustafa.uservault.data.datasource

import com.mustafa.uservault.data.dao.UserDao
import com.mustafa.uservault.data.entity.UserEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UserLocalDataSourceImpl @Inject constructor(
    private val userDao: UserDao
) : UserLocalDataSource {

    override suspend fun saveUser(user: UserEntity) {
        userDao.insertUser(user)
    }

    override fun getAllUsers(): Flow<List<UserEntity>> {
        return userDao.getAllUsers()
    }

}