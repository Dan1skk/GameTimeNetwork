package com.example.networkkit.data.mapper

import com.example.networkkit.data.dto.UserInfoDto
import com.example.networkkit.domain.model.UserInfoModel

/**
 *Мапперы для маппинга моделей юзера Data-domain
 *
 *Дата создания: 11.12.2026
 *
 *Номер участника: 1
 */

fun UserInfoDto.toDomain(): UserInfoModel {
    return UserInfoModel(
        id = this.id ?: "",
        fullName = this.fullName,
        userName = this.userName,
        phoneNumber = this.phoneNumber,
        userpic = this.userpic ?: ""
    )
}

fun UserInfoModel.toData(): UserInfoDto {
    return UserInfoDto(
        id = this.id.ifEmpty { null },
        fullName = this.fullName,
        userName = this.userName,
        phoneNumber = this.phoneNumber,
        userpic = this.userpic.ifEmpty { null }
    )
}