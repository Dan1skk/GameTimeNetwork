package com.example.networkkit.domain.model

/**
 *Чистая модель данных для игр
 *
 *Дата создания: 11.12.2026
 *
 *Номер участника: 1
 */

data class GameInfoModel(

    val id: Long = 0L,
    val createdAt: String = "",
    val creatorId: String = "",
    val opponentId: String = "",
    val winnerId: String = "",
    // waiting playing finished
    val status: String = "waiting",
    val gameName: String,
    // circle image
    val gameCategory: String,
    val winningPrice: Int,
    val gameDateFrom: String,
    val gameDateTo: String,
    val gameDescription: String,
    val gameNotification: Boolean,
    val imageUrl: String = ""

)