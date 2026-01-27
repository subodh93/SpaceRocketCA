package com.thesubodhgupta.spacerocketca.data.mapper

import com.thesubodhgupta.spacerocketca.data.local.entity.RocketEntity
import com.thesubodhgupta.spacerocketca.data.remote.dto.RocketDto
import com.thesubodhgupta.spacerocketca.domain.model.Rocket

private const val IMAGE_SEPARATOR = "|"

fun RocketDto.toEntity(): RocketEntity =
    RocketEntity(
        id = id,
        name = name,
        country = country,
        enginesCount = engines.number,
        flickrImagesCsv = flickrImages.joinToString(IMAGE_SEPARATOR),
        active = active,
        costPerLaunch = costPerLaunch,
        successRatePct = successRatePct,
        description = description,
        wikipedia = wikipedia,
        heightFeet = height.feet,
        diameterFeet = diameter.feet
    )

fun RocketEntity.toDomain(): Rocket =
    Rocket(
        id = id,
        name = name,
        country = country,
        enginesCount = enginesCount,
        flickrImages = if (flickrImagesCsv.isBlank()) {
            emptyList()
        } else {
            flickrImagesCsv.split(IMAGE_SEPARATOR)
        },
        active = active,
        costPerLaunch = costPerLaunch,
        successRatePct = successRatePct,
        description = description,
        wikipedia = wikipedia,
        heightFeet = heightFeet,
        diameterFeet = diameterFeet
    )

