package com.example.networkkit.domain.repository

import com.example.networkkit.domain.model.UserInfoModel

/**
 *Описание репозитория профиля аккаунта для работы с таблицей БД
 *
 *Дата создания: 11.12.2026
 *
 *Номер участника: 1
 */

interface ProfileRepository {
    suspend fun fetchUserData(): UserInfoModel
    suspend fun updateUserData(userInfoModel: UserInfoModel)
    suspend fun getUserById(userId: String): UserInfoModel
    suspend fun getAllUsers(): List<UserInfoModel>
}