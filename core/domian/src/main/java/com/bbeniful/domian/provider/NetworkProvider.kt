package com.bbeniful.domian.provider

import kotlinx.coroutines.flow.Flow

interface NetworkProvider {

    val hasNetwork: Flow<Boolean>
}