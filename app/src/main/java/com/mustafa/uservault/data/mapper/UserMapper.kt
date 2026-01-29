package com.mustafa.uservault.data.mapper

import com.mustafa.uservault.data.entity.UserEntity
import com.mustafa.uservault.domain.model.User

fun UserEntity.toDomain(): User {
    return User(
        id = id,
        name = name,
        age = age,
        jobTitle = jobTitle,
        gender = gender
    )
}

fun User.toEntity(): UserEntity {
    return UserEntity(
        id = id,
        name = name,
        age = age,
        jobTitle = jobTitle,
        gender = gender
    )
}

fun List<UserEntity>.toDomainList(): List<User> {
    return map { it.toDomain() }
}