package com.example.networkkit.data.repository

import android.util.Log
import com.example.networkkit.data.dto.GameInfoDto
import com.example.networkkit.data.mapper.toDomain
import com.example.networkkit.data.mapper.toDto
import com.example.networkkit.data.network.SupaBase
import com.example.networkkit.domain.model.GameInfoModel
import com.example.networkkit.domain.repository.GameRepository
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from

/**
 *Реализация репозитория игр для работы с таблицей БД
 *
 *Дата создания: 11.12.2026
 *
 *Номер участника: 1
 */


class GameRepositoryImpl : GameRepository {
    private val tag = "GameRepositoryImpl"
    private val supabase = SupaBase.supabase
    private suspend fun getUserId(): String {
        supabase.auth.awaitInitialization()
        return supabase.auth.currentUserOrNull()?.id
            ?: throw IllegalStateException("UserID is not found")
    }

    override suspend fun createGame(gameInfoModel: GameInfoModel) {
        val dto = gameInfoModel.toDto()
        try {
            supabase.from("gamesdata")
                .insert(dto)
            Log.i(tag, "Successfully game created")
        } catch (e: Exception) {
            Log.e(tag, e.message.toString())
            throw Exception(e.message.toString())
        }
    }

    override suspend fun fetchGameList(): List<GameInfoModel> {
        try {
            val result = supabase.from("gamesdata")
                .select()
                .decodeList<GameInfoDto>()
                .map { it.toDomain() }
            Log.i(tag, "Successfully fetched all games list")
            return result
        } catch (e: Exception) {
            Log.e(tag, e.message.toString())
            throw Exception(e.message.toString())
        }
    }

    override suspend fun fetchGameInfo(gameId: Long): GameInfoModel {
        try {
            val dto = supabase.from("gamesdata")
                .select() {
                    filter {
                        eq("id", gameId)
                    }
                }
                .decodeSingle<GameInfoDto>()
            Log.d(tag, "Successfully fetched game info")
            return dto.toDomain()
        } catch (e: Exception) {
            Log.e(tag, e.message.toString())
            throw Exception(e.message.toString())
        }
    }

    override suspend fun connectGame(gameId: Long) {
        val currentUserId = getUserId()
        try {
            supabase.from("gamesdata")
                .update({
                    set("opponent_id", currentUserId)
                    set("status", "playing")
                }) {
                    filter { eq("id", gameId) }
                }
            Log.d(tag, "Successfully joined game")
        } catch (e: Exception) {
            Log.e(tag, e.message.toString())
            throw Exception(e.message.toString())
        }
    }

    override suspend fun fetchPlayerStats(): List<GameInfoModel> {
        val currentUserId = getUserId()

        try {
            val result = supabase.from("gamesdata")
                .select() {
                    filter {
                        or {
                            eq("creator_id", currentUserId)
                            eq("opponent_id", currentUserId)
                        }
                    }
                }
                .decodeList<GameInfoDto>()
                .map { it.toDomain() }
            Log.d(tag, "Successfully fetched user game stats")
            return result
        } catch (e: Exception) {
            Log.e(tag, e.message.toString())
            throw Exception(e.message.toString())
        }
    }

    override suspend fun gameWin(gameId: Long) {
        val currentUserID = getUserId()
        try {
            supabase.from("gamesdata")
                .update({
                    set("winner_id", currentUserID)
                    set("status", "finished")
                }) {
                    filter {
                        eq("id", gameId)
                    }
                }
            Log.d(tag, "Successfully registration game win by current user")
        } catch (e: Exception) {
            Log.e(tag, e.message.toString())
            throw Exception(e.message.toString())
        }
    }

    override suspend fun gameLoose(gameId: Long, opponentId: String) {
        try {
            supabase.from("gamesdata")
                .update({
                    set("winner_id", opponentId)
                    set("status", "finished")
                }) {
                    filter {
                        eq("id", gameId)
                    }
                }
            Log.d(tag, "Successfully registration game loose by current user")
        } catch (e: Exception) {
            Log.e(tag, e.message.toString())
            throw Exception(e.message.toString())
        }
    }

}