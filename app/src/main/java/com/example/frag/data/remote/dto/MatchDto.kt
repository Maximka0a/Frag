package com.example.frag.data.remote.dto

import com.example.frag.domain.model.Match
import com.example.frag.domain.model.MatchStatus
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.Instant

@Serializable
data class MatchDto(
    @SerialName("id") val id: Long?,
    @SerialName("name") val name: String?,
    @SerialName("begin_at") val beginAt: String?,
    @SerialName("results") val results: List<MatchResultDto>? = null,
    @SerialName("number_of_games") val numberOfGames: Int?,
    @SerialName("status") val status: String?,
    @SerialName("opponents") val opponents: List<OpponentWrapperDto>?,
    @SerialName("league") val league: LeagueDto?
)

fun MatchDto.toDomain(): Match {
    val teamADto = opponents?.getOrNull(0)?.opponent
    val teamBDto = opponents?.getOrNull(1)?.opponent

    val scoreA = results?.find { it.teamId == teamADto?.id }?.score ?: 0
    val scoreB = results?.find { it.teamId == teamBDto?.id }?.score ?: 0

    val parsedStartTime = beginAt?.let { rawDate ->
        runCatching { Instant.parse(rawDate) }.getOrNull()
    }

    val statusEnum = when (status) {
        "not_started" -> MatchStatus.NOT_STARTED
        "running"     -> MatchStatus.RUNNING
        "finished"    -> MatchStatus.FINISHED
        "canceled"    -> MatchStatus.CANCELED
        else          -> MatchStatus.UNKNOWN
    }

    return Match(
        id = id ?: 0L,
        name = name.orEmpty(),
        startTime = parsedStartTime,
        numberOfGames = numberOfGames ?: 1,
        status = statusEnum,
        teamA = teamADto?.toDomain(),
        teamB = teamBDto?.toDomain(),
        scoreA = scoreA,
        scoreB = scoreB,
        league = league?.toDomain()
    )
}
//как мы будем  результаты находить