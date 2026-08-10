package com.example.frag.data.remote.dto

import com.example.frag.domain.model.Team
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TeamDto(
    @SerialName("id") val id: Long?,
    @SerialName("name") val name: String?,
    @SerialName("acronym") val acronym: String?,
    @SerialName("image_url") val imageUrl: String?
)

fun TeamDto.toDomain(): Team {
    return Team(
        id = id ?: 0L,
        name = name.orEmpty(),
        logoUrl = imageUrl?: "",
        acronym = acronym.orEmpty()
    )
}