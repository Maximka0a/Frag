package com.example.frag.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class OpponentWrapperDto(
    @SerialName("type") val type: String?,
    @SerialName("opponent") val opponent: TeamDto?
)