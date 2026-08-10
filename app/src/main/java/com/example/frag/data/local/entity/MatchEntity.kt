package com.example.frag.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.frag.domain.model.League
import com.example.frag.domain.model.Match
import com.example.frag.domain.model.MatchStatus
import com.example.frag.domain.model.Team
import kotlin.time.Instant

@Entity(tableName = "matches")
data class MatchEntity(
    @PrimaryKey
    val id: Long,

    val name: String,
    val beginAt: String?,

    val numberOfGames: Int,
    val status: String,

    val scoreA: Int,
    val scoreB: Int,

    val leagueId: Long?,
    val leagueName: String?,
    val leagueLogo: String?,

    val teamAId: Long?,
    val teamAName: String?,
    val teamALogo: String?,
    val teamAAcronym: String?,

    val teamBId: Long?,
    val teamBName: String?,
    val teamBLogo: String?,
    val teamBAcronym: String?
)

fun MatchEntity.toDomain() = Match(
    id = id,
    name = name,

    startTime = beginAt?.let {
        runCatching { Instant.parse(it) }.getOrNull()
    },

    numberOfGames = numberOfGames,

    status = runCatching {
        MatchStatus.valueOf(status)
    }.getOrDefault(MatchStatus.UNKNOWN),

    teamA = if (teamAId != null) {
        Team(
            id = teamAId,
            name = teamAName.orEmpty(),
            logoUrl = teamALogo.orEmpty(),
            acronym = teamAAcronym.orEmpty()
        )
    } else {
        null
    },

    teamB = if (teamBId != null) {
        Team(
            id = teamBId,
            name = teamBName.orEmpty(),
            logoUrl = teamBLogo.orEmpty(),
            acronym = teamBAcronym.orEmpty()
        )
    } else {
        null
    },

    scoreA = scoreA,
    scoreB = scoreB,

    league = if (leagueId != null) {
        League(
            id = leagueId,
            name = leagueName.orEmpty(),
            logoUrl = leagueLogo.orEmpty()
        )
    } else {
        null
    }
)

fun Match.toEntity() = MatchEntity(
    id = id,
    name = name,

    beginAt = startTime?.toString(),

    numberOfGames = numberOfGames,
    status = status.name,

    scoreA = scoreA,
    scoreB = scoreB,

    leagueId = league?.id,
    leagueName = league?.name,
    leagueLogo = league?.logoUrl,

    teamAId = teamA?.id,
    teamAName = teamA?.name,
    teamALogo = teamA?.logoUrl,
    teamAAcronym = teamA?.acronym,

    teamBId = teamB?.id,
    teamBName = teamB?.name,
    teamBLogo = teamB?.logoUrl,
    teamBAcronym = teamB?.acronym
)