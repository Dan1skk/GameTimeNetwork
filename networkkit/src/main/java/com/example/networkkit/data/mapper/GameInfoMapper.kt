package com.example.networkkit.data.mapper

import com.example.networkkit.data.dto.GameInfoDto
import com.example.networkkit.domain.model.GameInfoModel

fun GameInfoDto.toDomain(): GameInfoModel {
    return GameInfoModel(
        id = this.id ?: 0L,
        createdAt = this.createdAt ?: "",
        creatorId = this.creatorId ?: "",
        opponentId = this.opponentId ?: "",
        winnerId = this.winnerId ?: "",
        status = this.gameStatus,
        gameName = this.gameName,
        gameCategory = this.gameCategory,
        winningPrice = this.winningPrice,
        gameDateFrom = this.gameDateFrom,
        gameDateTo = this.gameDateTo,
        gameDescription = this.gameDescription,
        gameNotification = this.gameNotification,
        imageUrl = this.imageUrl ?: ""
    )
}

fun GameInfoModel.toDto(): GameInfoDto {
    return GameInfoDto(
        id = if (this.id == 0L) null else this.id,
        creatorId = this.creatorId.ifEmpty { null },
        createdAt = this.createdAt.ifEmpty { null },
        opponentId = this.opponentId.ifEmpty { null },
        winnerId = this.winnerId.ifEmpty { null },
        gameStatus = this.status,
        gameName = this.gameName,
        gameCategory = this.gameCategory,
        winningPrice = this.winningPrice,
        gameDateFrom = this.gameDateFrom,
        gameDateTo = this.gameDateTo,
        gameDescription = this.gameDescription,
        gameNotification = this.gameNotification,
        imageUrl = this.imageUrl.ifEmpty { null }
    )
}