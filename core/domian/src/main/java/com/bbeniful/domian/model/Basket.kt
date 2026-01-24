package com.bbeniful.domian.model

import kotlinx.serialization.Serializable

@Serializable
data class Basket(
    val id: Int = 0,
    val items: List<Watch> = emptyList(),
    val totalPrice: Double = 0.0,
)

val Basket.calculateTotalPrice: Double
    get() = this.items.sumOf { it.price }