package com.mustafa.uservault.domain.usecase

import com.mustafa.uservault.domain.model.User
import com.mustafa.uservault.domain.repository.UserRepository
import javax.inject.Inject

class SaveUserUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(user: User) {
        userRepository.saveUser(user)
    }
}