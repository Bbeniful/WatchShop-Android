package com.bbeniful.domian.usecase

import com.bbeniful.domian.repository.BasketRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.map

class GetBasketItemCountUseCase @Inject constructor(
    private val basketRepository: BasketRepository
) {
    suspend operator fun invoke() = basketRepository.getItems().map {
        it.size
    }
}