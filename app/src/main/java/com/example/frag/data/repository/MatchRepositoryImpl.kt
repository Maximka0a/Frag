package com.example.frag.data.repository

import com.example.frag.data.local.dao.MatchDao
import com.example.frag.data.local.entity.toDomain
import com.example.frag.data.local.entity.toEntity
import com.example.frag.data.remote.api.MatchApi
import com.example.frag.data.remote.dto.toDomain
import com.example.frag.domain.model.Match
import com.example.frag.domain.repository.MatchRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class MatchRepositoryImpl @Inject constructor(
    private val api: MatchApi,
    private val dao: MatchDao
): MatchRepository {
    override fun observeMatch(): Flow<List<Match>> {
        return  dao.getAll().map { entities -> entities.map { it.toDomain() } }
    }

    override suspend fun refresh() {
        val fromNetwork = api.getUpcomingMatches().map { it.toDomain() }
        dao.clear()
        dao.insertAll(fromNetwork.map { it.toEntity() })
    }
}