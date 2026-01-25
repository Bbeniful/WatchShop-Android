package com.bbeniful.watchshop.state

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import com.bbeniful.domian.provider.NetworkProvider
import com.bbeniful.domian.usecase.GetBasketItemCountUseCase
import com.bbeniful.presentation.navigation.BasketRoute
import com.bbeniful.presentation.navigation.WatchesRoute
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch


class AppState(
    coroutineScope: CoroutineScope,
    private val getBasketItemCountUseCase: GetBasketItemCountUseCase,
    private var networkState: NetworkProvider
) {

    val isOnTopDestination: Boolean
        get() = backStack.last() == WatchesRoute

    val notOnBasketDestination: Boolean
        get() = backStack.last() != BasketRoute

    var basketItemCount by mutableIntStateOf(0)
        private set

    var isNetworkConnected by mutableStateOf(true)
        private set

    init {
        coroutineScope.launch {
            getBasketItemCountUseCase().collect { count ->
                basketItemCount = count
            }
        }

        coroutineScope.launch {
            networkState.hasNetwork.collect { hasNetwork ->
                isNetworkConnected= hasNetwork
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
    getBasketItemCountUseCase: GetBasketItemCountUseCase,
    networkState: NetworkProvider
) = remember {
    AppState(
        coroutineScope = coroutineScope,
        getBasketItemCountUseCase = getBasketItemCountUseCase,
        networkState = networkState
    )
}