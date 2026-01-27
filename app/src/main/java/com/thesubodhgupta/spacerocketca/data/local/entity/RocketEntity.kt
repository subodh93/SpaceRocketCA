package com.thesubodhgupta.spacerocketca.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "rockets")
data class RocketEntity(
    @PrimaryKey val id: String,
    val name: String,
    val country: String,
    val enginesCount: Int,
    val flickrImagesCsv: String,
    val active: Boolean,
    val costPerLaunch: Long,
    val successRatePct: Int,
    val description: String,
    val wikipedia: String,
    val heightFeet: Double?,
    val diameterFeet: Double?
)

