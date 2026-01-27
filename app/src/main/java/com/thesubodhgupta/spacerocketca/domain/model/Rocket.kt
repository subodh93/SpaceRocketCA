package com.thesubodhgupta.spacerocketca.domain.model

data class Rocket(
    val id: String,
    val name: String,
    val country: String,
    val enginesCount: Int,
    val flickrImages: List<String>,
    val active: Boolean,
    val costPerLaunch: Long,
    val successRatePct: Int,
    val description: String,
    val wikipedia: String,
    val heightFeet: Double?,
    val diameterFeet: Double?
)

