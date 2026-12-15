package com.example.networkkit.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GameInfoDto(
    @SerialName("id")
    val id: Long? = null,
    @SerialName("created_at")
    val createdAt: String? = null,
    @SerialName("creator_id")
    val creatorId: String? = null,
    @SerialName("opponet_id")
    val opponentId: String? = null,
    @SerialName("winner_id")
    val winnerId: String? = null,
    @SerialName("status")
    val gameStatus: String = "waiting",
    @SerialName("name")
    val gameName: String,
    @SerialName("category")
    val gameCategory: String,
    @SerialName("winning_price")
    val winningPrice: Int,
    @SerialName("date_from")
    val gameDateFrom: String,
    @SerialName("date_to")
    val gameDateTo: String,
    @SerialName("description")
    val gameDescription: String,
    @SerialName("notification")
    val gameNotification: Boolean,
    @SerialName("image_url")
    val imageUrl: String? = null
)
