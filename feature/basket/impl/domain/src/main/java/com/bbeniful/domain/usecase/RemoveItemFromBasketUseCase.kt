package com.bbeniful.domain.usecase

import com.bbeniful.domian.model.Watch
import com.bbeniful.domian.repository.BasketRepository
import jakarta.inject.Inject

class RemoveItemFromBasketUseCase @Inject constructor(
    private val basketRepository: BasketRepository

) {
    suspend operator fun invoke(watch: Watch) = basketRepository.remove(watch = watch)
}