package com.example.networkkit.domain.repository

import com.example.networkkit.domain.model.GameInfoModel

/**
 *Описание репозитория игр для работы с БД
 *
 *Дата создания: 11.12.2026
 *
 *Номер участника: 1
 */

interface GameRepository {
    suspend fun createGame(gameInfoModel: GameInfoModel)
    suspend fun fetchGameList(): List<GameInfoModel>
    suspend fun fetchGameInfo(gameId: Long): GameInfoModel
    suspend fun connectGame(gameId: Long)
    suspend fun fetchPlayerStats(): List<GameInfoModel>
    suspend fun gameWin(gameId: Long)
    suspend fun gameLoose(gameId: Long, opponentId: String)
}