package com.bbeniful.data.mapper

import com.bbeniful.data.model.BasketEntity
import com.bbeniful.domian.model.Basket

val Basket.toEntity: BasketEntity
    get() = BasketEntity(
        id = id,
        items = items,
        totalPrice = totalPrice
    )

val BasketEntity.toModel: Basket
    get() = Basket(
        id = id,
        items = items,
        totalPrice = totalPrice
    )