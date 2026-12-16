package com.example.networkkit.data.repository

import android.util.Log
import com.example.networkkit.data.dto.UserInfoDto
import com.example.networkkit.data.mapper.toData
import com.example.networkkit.data.mapper.toDomain
import com.example.networkkit.data.network.SupaBase
import com.example.networkkit.domain.model.UserInfoModel
import com.example.networkkit.domain.repository.ProfileRepository
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns

/**
 *Реализация репозитория работы с профилем для работы с таблицей БД
 *
 *Дата создания: 11.12.2026
 *
 *Номер участника: 1
 */

class ProfileRepositoryImpl : ProfileRepository {
    private val supabase = SupaBase.supabase

    override suspend fun getAllUsers(): List<UserInfoModel> {
        try {
            val result = supabase.from("usersdata")
                .select()
                .decodeList<UserInfoDto>()
                .map { it.toDomain() }
            Log.d("DATA", "Successfully fetch users list")
            return result
        } catch (e: Exception) {
            Log.e("DATA", e.message.toString())
            throw Exception(e.message.toString())
        }
    }

    override suspend fun getUserById(userId: String): UserInfoModel {
        try {
            val result = supabase.from("usersdata")
                .select() {
                    filter {
                        eq("id", userId)
                    }
                }
                .decodeSingle<UserInfoDto>()
            Log.d("DATA", "Successfully fetched user by id")
            return result.toDomain()
        } catch (e: Exception) {
            Log.e("DATA", e.message.toString())
            throw Exception(e.message.toString())
        }
    }

    private suspend fun userId(): String {
        supabase.auth.awaitInitialization()
        return supabase.auth.currentUserOrNull()?.id
            ?: throw IllegalStateException("UserID isn't found")
    }

    override suspend fun fetchUserData(): UserInfoModel {
        try {
            val dto = supabase.from("usersdata")
                .select() {
                    filter {
                        eq("id", userId())
                    }
                }
                .decodeSingle<UserInfoDto>()
            Log.i("DATA", "Successfully fetch userdata")
            return dto.toDomain()
        } catch (e: Exception) {
            Log.e("DATA", e.message.toString())
            throw Exception(e.message.toString())
        }
    }

    override suspend fun updateUserData(userInfoModel: UserInfoModel) {
        try {
            val userData = userInfoModel.toData()

            supabase.from("usersdata")
                .update(userData) {
                    filter {
                        eq("id", userId())
                    }
                }
            Log.i("DATA", "Successfully updated userdata")

        } catch (e: Exception) {
            Log.e("DATA", e.message.toString())
            throw Exception(e.message.toString())
        }
    }

}