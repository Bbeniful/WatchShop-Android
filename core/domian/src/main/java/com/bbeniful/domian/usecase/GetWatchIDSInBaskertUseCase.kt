package com.bbeniful.domian.usecase

import com.bbeniful.domian.repository.BasketRepository
import javax.inject.Inject

class GetWatchIDSInBasketUseCase @Inject constructor(
    private val repository: BasketRepository
) {
    suspend operator fun invoke() = repository.getBasket()?.items?.map {
        it.id
    }
}