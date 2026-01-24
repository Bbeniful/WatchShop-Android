package com.bbeniful.domain.usecase

import com.bbeniful.domian.model.Watch
import com.bbeniful.domian.repository.BasketRepository
import jakarta.inject.Inject

class AddItemToBasketUseCase @Inject constructor(
    private val basketRepository: BasketRepository
)  {

    suspend operator fun invoke(watch: Watch) {
        basketRepository.add(watch)
    }
}