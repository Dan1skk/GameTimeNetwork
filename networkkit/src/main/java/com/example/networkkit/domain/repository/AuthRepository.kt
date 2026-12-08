package com.example.networkkit.domain.repository

interface AuthRepository {
    suspend fun SignInWithEmail(mail: String, pass: String)
    suspend fun SignUpWithEmail(
        mail: String,
        pass: String,
        fullName: String,
        userName: String,
        poneNumber: String,
    )
}