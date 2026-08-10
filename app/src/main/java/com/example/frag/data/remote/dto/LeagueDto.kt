package com.example.frag.data.remote.dto

import com.example.frag.domain.model.League
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LeagueDto(
    @SerialName("id") val id: Long?,
    @SerialName("name") val name: String?,
    @SerialName("image_url") val imageUrl: String?
)

fun LeagueDto.toDomain(): League {
    return League(
        id = id ?: 0L,
        name = name.orEmpty(),
        logoUrl = imageUrl ?: ""
    )
}