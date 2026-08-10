package com.example.frag.domain.model

import kotlin.time.Instant

data class Match(
    val id: Long,
    val name: String,
    val startTime: Instant?,
    val numberOfGames: Int,
    val status: MatchStatus,
    val teamA: Team?,
    val teamB: Team?,
    val scoreA: Int,
    val scoreB: Int,
    val league: League?
)