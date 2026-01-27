package com.thesubodhgupta.spacerocketca.domain.usecase

import com.thesubodhgupta.spacerocketca.domain.model.Rocket
import com.thesubodhgupta.spacerocketca.domain.repository.RocketRepository
import kotlinx.coroutines.flow.Flow

class GetRocketsUseCase(
    private val repository: RocketRepository
) {
    operator fun invoke(): Flow<List<Rocket>> = repository.getRockets()
}

