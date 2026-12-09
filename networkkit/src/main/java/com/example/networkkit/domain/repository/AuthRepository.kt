package com.example.networkkit.domain.repository

import com.example.networkkit.domain.model.UserInfoModel
import io.github.jan.supabase.auth.user.UserInfo

interface AuthRepository {
    suspend fun SignInWithEmail(mail: String, pass: String)
    suspend fun SignUpWithEmail(mail: String, pass: String, userInfoModel: UserInfoModel)
    suspend fun LogOut()
}