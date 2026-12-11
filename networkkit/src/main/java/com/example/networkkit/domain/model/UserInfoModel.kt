package com.example.networkkit.domain.model

/**
 *Чистая модель данных для аккаунта юзера
 *
 *Дата создания: 11.12.2026
 *
 *Номер участника: 1
 */

data class UserInfoModel(
    val id: String = "",
    val fullName: String = "",
    val userName: String = "",
    val phoneNumber: String = "",
    val userpic: String = ""
)
