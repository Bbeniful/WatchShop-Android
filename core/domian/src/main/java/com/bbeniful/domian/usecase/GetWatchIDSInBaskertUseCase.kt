package com.bbeniful.domian.usecase

import com.bbeniful.domian.repository.BasketRepository
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetWatchIDSInBasketUseCase @Inject constructor(
    private val repository: BasketRepository
) {
    suspend operator fun invoke() = repository.getBasketFLow().map {
        it?.items?.map { it.id }
    }
}