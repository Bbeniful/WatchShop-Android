package com.bbeniful.domain.usecase

import com.bbeniful.domian.repository.BasketRepository
import jakarta.inject.Inject

class GetBasketUseCase @Inject constructor(
    private val basketRepository: BasketRepository
) {
    suspend operator fun invoke() = basketRepository.getBasketFLow()
}