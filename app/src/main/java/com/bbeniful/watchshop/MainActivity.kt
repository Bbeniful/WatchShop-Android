package com.bbeniful.watchshop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.EntryProviderScope
import com.bbeniful.domian.provider.NetworkProvider
import com.bbeniful.domian.usecase.GetBasketItemCountUseCase
import com.bbeniful.presentation.navigation.BasketRoute
import com.bbeniful.presentation.navigator.Navigator
import com.bbeniful.watchshop.navigation.Navigation
import com.bbeniful.watchshop.state.AppState
import com.bbeniful.watchshop.state.rememberAppState
import com.bbeniful.watchshop.ui.theme.WatchShopTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var getBasketItemCountUseCase: GetBasketItemCountUseCase

    @Inject
    lateinit var networkState: NetworkProvider

    @Inject
    lateinit var entryBuilders: Set<@JvmSuppressWildcards EntryProviderScope<Any>.() -> Unit>

    @Inject
    lateinit var navigator: Navigator


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WatchShopTheme {

                val appState =
                    rememberAppState(
                        getBasketItemCountUseCase = getBasketItemCountUseCase,
                        networkState = networkState,
                        navigator = navigator
                    )

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = { HeaderBar(appState = appState) }
                ) { innerPadding ->

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        if (appState.isNetworkConnected) {
                            Navigation(
                                navigator = navigator,
                                entryBuilders = entryBuilders
                            )
                        } else {
                            Box(modifier = Modifier.fillMaxSize()) {
                                Text(text = "No network connection")
                            }
                        }

                    }
                }
            }
        }
    }
}

@Composable
private fun BasketIcon(count: Int = 0, onClick: () -> Unit = {}) {
    Box(
        modifier = Modifier
            .size(50.dp)
            .clickable {
                onClick()
            }) {

        Icon(
            modifier = Modifier.align(Alignment.Center),
            painter = painterResource(R.drawable.baseline_add_shopping_cart_24),
            contentDescription = null
        )

        if (count > 0) {
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .background(Color.Red, CircleShape)
                    .align(Alignment.TopEnd),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = count.toString(),
                    color = Color.White,
                    fontSize = 20.sp,
                    lineHeight = 20.sp
                )
            }
        }
    }
}

@Composable
internal fun HeaderBar(appState: AppState) {

    val horizontalArr = if (!appState.isOnTopDestination)
        Arrangement.SpaceBetween
    else
        Arrangement.End
    Row(
        modifier = Modifier
            .padding(top = 50.dp, end = 20.dp, start = 10.dp)
            .fillMaxWidth()
            .height(50.dp),
        horizontalArrangement = horizontalArr

    ) {
        AnimatedVisibility(visible = !appState.isOnTopDestination) {
            IconButton(onClick = {
                appState.back()
            }) {
                Icon(
                    painter = painterResource(R.drawable.outline_arrow_back_24),
                    contentDescription = "back"
                )
            }
        }

        AnimatedVisibility(
            visible = appState.isOnTopDestination || (appState.basketItemCount > 0 && appState.notOnBasketDestination)
        ) {
            BasketIcon(count = appState.basketItemCount) {
                appState.navigateTo(BasketRoute)
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    WatchShopTheme {
        BasketIcon(0)
    }
}