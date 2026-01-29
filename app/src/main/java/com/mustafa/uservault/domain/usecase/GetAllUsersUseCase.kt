package com.mustafa.uservault.domain.usecase

import com.mustafa.uservault.domain.model.User
import com.mustafa.uservault.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllUsersUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(): Flow<List<User>> {
        return userRepository.getAllUsers()
    }
}