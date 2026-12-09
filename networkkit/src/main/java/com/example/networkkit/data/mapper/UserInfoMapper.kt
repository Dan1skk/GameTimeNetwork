package com.example.networkkit.data.mapper

import com.example.networkkit.data.dto.UserInfoDto
import com.example.networkkit.domain.model.UserInfoModel

fun UserInfoDto.toDomain(): UserInfoModel {
    return UserInfoModel(
        id = this.id ?: "",
        fullName = this.fullName,
        userName = this.userName,
        phoneNumber = this.phoneNumber
    )
}

fun UserInfoModel.toData(): UserInfoDto {
    return UserInfoDto(
        id = this.id.ifEmpty { null },
        fullName = this.fullName,
        userName = this.userName,
        phoneNumber = this.phoneNumber
    )
}