package com.example.networkkit.domain.repository

import com.example.networkkit.domain.model.UserInfoModel
import io.github.jan.supabase.auth.user.UserInfo

/**
 *Описание репозитория авторизации для работы с БД
 *
 *Дата создания: 11.12.2026
 *
 *Номер участника: 1
 */

interface AuthRepository {
    suspend fun SignInWithEmail(mail: String, pass: String)
    suspend fun SignUpWithEmail(mail: String, pass: String, userInfoModel: UserInfoModel)
    suspend fun LogOut()
    suspend fun GetUserId(): String
}