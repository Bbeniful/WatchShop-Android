package com.bbeniful.domian.model

import kotlinx.serialization.Serializable


@Serializable
data class Watch(
    val id: Int = 0,
    val imageRes: String,
    val name: String = "",
    val description: String = "",
    val price: Double = 0.0,
)