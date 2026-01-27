package com.thesubodhgupta.spacerocketca.data.remote.dto

import com.squareup.moshi.Json

data class RocketDto(
    val id: String,
    val name: String,
    val country: String,
    val active: Boolean,
    @Json(name = "cost_per_launch") val costPerLaunch: Long,
    @Json(name = "success_rate_pct") val successRatePct: Int,
    val description: String,
    val wikipedia: String,
    @Json(name = "flickr_images") val flickrImages: List<String>,
    val height: DimensionDto,
    val diameter: DimensionDto,
    val engines: EnginesDto
)

data class DimensionDto(
    val feet: Double?
)

data class EnginesDto(
    val number: Int
)

