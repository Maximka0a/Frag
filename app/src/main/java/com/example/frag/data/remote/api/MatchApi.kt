package com.example.frag.data.remote.api

import com.example.frag.data.remote.dto.MatchDto
import retrofit2.http.GET
import retrofit2.http.Query

interface MatchApi {

    @GET("csgo/matches/upcoming")
    suspend fun getUpcomingMatches(
        @Query("per_page") perPage: Int = 30
    ): List<MatchDto>

}