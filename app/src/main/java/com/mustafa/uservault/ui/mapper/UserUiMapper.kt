package com.mustafa.uservault.ui.mapper

import com.mustafa.uservault.domain.model.User
import com.mustafa.uservault.ui.model.UserUiModel

fun User.toUiModel(): UserUiModel {
    return UserUiModel(
        id = id,
        name = name,
        age = age.toString(),
        jobTitle = jobTitle,
        gender = gender
    )
}

fun UserUiModel.toDomain(): User {
    return User(
        id = id,
        name = name,
        age = age.toIntOrNull() ?: 0,
        jobTitle = jobTitle,
        gender = gender
    )
}

fun List<User>.toUiModelList(): List<UserUiModel> {
    return map { it.toUiModel() }
}
