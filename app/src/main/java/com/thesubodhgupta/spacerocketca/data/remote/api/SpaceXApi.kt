package com.thesubodhgupta.spacerocketca.data.remote.api

import com.thesubodhgupta.spacerocketca.data.remote.dto.RocketDto
import retrofit2.http.GET
import retrofit2.http.Path

interface SpaceXApi {

    @GET("v4/rockets")
    suspend fun getRockets(): List<RocketDto>

    @GET("v4/rockets/{id}")
    suspend fun getRocketDetail(@Path("id") id: String): RocketDto
}

