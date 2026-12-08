package com.example.networkkit.data.repository

import com.example.networkkit.data.network.SupaBase
import com.example.networkkit.domain.repository.AuthRepository
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.postgrest.from

class AuthRepositoryImpl() : AuthRepository {
    private val supabase = SupaBase.supabase

    override suspend fun SignInWithEmail(mail: String, pass: String) {
        try {
            supabase.auth.signInWith(Email) {
                email = mail
                password = pass
            }
        } catch (e: Exception) {
            throw Exception(e.message.toString())
        }
    }

    override suspend fun SignUpWithEmail(
        mail: String,
        pass: String,
        fullName: String,
        userName: String,
        poneNumber: String
    ) {
        try {
            supabase.auth.signUpWith(Email) {
                email = mail
                password = pass

                val userAuthId = supabase.auth.currentUserOrNull()?.id

                supabase.from("usersdata").insert()
                TODO("сделать дто для дата слоя, модель для домейна, передавать модель, получать result")

            }
        } catch (e: Exception) {
            throw Exception(e.message.toString())
        }
    }

}