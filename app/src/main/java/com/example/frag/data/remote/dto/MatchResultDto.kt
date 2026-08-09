package com.example.frag.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MatchResultDto(
    @SerialName("team_id") val teamId: Long?,
    @SerialName("score") val score: Int?
)