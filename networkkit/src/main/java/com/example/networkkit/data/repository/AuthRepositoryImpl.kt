package com.example.networkkit.data.repository

import android.util.Log
import com.example.networkkit.data.mapper.toData
import com.example.networkkit.data.network.SupaBase
import com.example.networkkit.domain.model.UserInfoModel
import com.example.networkkit.domain.repository.AuthRepository
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.auth.user.UserInfo
import io.github.jan.supabase.postgrest.from

/**
 *Реализация репозитория авторизации для работы с таблицей БД
 *
 *Дата создания: 11.12.2026
 *
 *Номер участника: 1
 */

class AuthRepositoryImpl() : AuthRepository {
    private val supabase = SupaBase.supabase
    private suspend fun userAuthId(): String {
        supabase.auth.awaitInitialization()
        val userId = supabase.auth.currentUserOrNull()?.id
        return userId ?: throw IllegalStateException("UserId error")
    }

    override suspend fun GetUserId(): String {
        return userAuthId()
    }

    override suspend fun SignInWithEmail(mail: String, pass: String) {
        try {
            supabase.auth.signInWith(Email) {
                email = mail
                password = pass
            }
        } catch (e: Exception) {
            Log.e("DATA layer", e.message.toString())
            throw Exception(e.message.toString())
        }
    }

    override suspend fun SignUpWithEmail(mail: String, pass: String, userInfoModel: UserInfoModel) {
        try {
            supabase.auth.signUpWith(Email) {
                email = mail
                password = pass
            }

            val userData = userInfoModel.toData()

            supabase.from("usersdata").insert(userData)

            Log.i("DATA layer", "Successfully signed up")

        } catch (e: Exception) {
            Log.e("DATA layer", e.message.toString())
            throw Exception(e.message.toString())
        }
    }

    override suspend fun LogOut() {
        supabase.auth.signOut()
        Log.i("DATA layer", "User is LOGGED OUT")
    }

}