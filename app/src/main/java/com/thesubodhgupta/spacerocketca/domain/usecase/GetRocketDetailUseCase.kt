package com.thesubodhgupta.spacerocketca.domain.usecase

import com.thesubodhgupta.spacerocketca.domain.model.Rocket
import com.thesubodhgupta.spacerocketca.domain.repository.RocketRepository
import kotlinx.coroutines.flow.Flow

class GetRocketDetailUseCase(
    private val repository: RocketRepository
) {
    operator fun invoke(id: String): Flow<Rocket?> = repository.getRocketById(id)
}

