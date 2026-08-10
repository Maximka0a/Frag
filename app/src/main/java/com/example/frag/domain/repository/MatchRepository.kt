package com.example.frag.domain.repository

import com.example.frag.domain.model.Match
import kotlinx.coroutines.flow.Flow


interface MatchRepository {

    fun observeMatch(): Flow<List<Match>>

    suspend fun refresh()

}