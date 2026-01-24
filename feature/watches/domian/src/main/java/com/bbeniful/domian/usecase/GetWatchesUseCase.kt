package com.bbeniful.domian.usecase

import com.bbeniful.domian.repository.WatchRepository
import jakarta.inject.Inject

class GetWatchesUseCase @Inject constructor(
    private val watchRepository: WatchRepository
) {
    suspend operator fun invoke() = watchRepository.getWatches()
}