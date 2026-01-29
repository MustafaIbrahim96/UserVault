package com.mustafa.uservault.data.repositoryImpl

import com.mustafa.uservault.data.datasource.UserLocalDataSource
import com.mustafa.uservault.data.mapper.toDomainList
import com.mustafa.uservault.data.mapper.toEntity
import com.mustafa.uservault.domain.model.User
import com.mustafa.uservault.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val localDataSource: UserLocalDataSource
) : UserRepository {

    override suspend fun saveUser(user: User) {
        localDataSource.saveUser(user.toEntity())
    }

    override suspend fun getAllUsers(): Flow<List<User>> {
        return localDataSource.getAllUsers().map { entities ->
            entities.toDomainList()
        }
    }

}