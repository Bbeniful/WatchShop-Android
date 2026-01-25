package com.bbeniful.watchshop.state

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import com.bbeniful.domian.usecase.GetBasketItemCountUseCase
import com.bbeniful.presentation.navigation.BasketRoute
import com.bbeniful.presentation.navigation.WatchesRoute
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch


class AppState(
    coroutineScope: CoroutineScope,
    private val getBasketItemCountUseCase: GetBasketItemCountUseCase
) {

    val isOnTopDestination: Boolean
        get() = backStack.last() == WatchesRoute

    val notOnBasketDestination: Boolean
        get() = backStack.last() != BasketRoute

    var basketItemCount by mutableIntStateOf(0)
        private set

    init {
        coroutineScope.launch {
            getBasketItemCountUseCase().collect { count ->
                basketItemCount = count
            }
        }
    }

    val backStack = mutableStateListOf<Any>(WatchesRoute)

    fun navigateTo(route: Any) = backStack.add(route)

    fun back() = backStack.removeLastOrNull()
}

@Composable
fun rememberAppState(
    coroutineScope: CoroutineScope = rememberCoroutineScope(),
    getBasketItemCountUseCase: GetBasketItemCountUseCase
) = remember {
    AppState(
        coroutineScope = coroutineScope,
        getBasketItemCountUseCase = getBasketItemCountUseCase
    )
}