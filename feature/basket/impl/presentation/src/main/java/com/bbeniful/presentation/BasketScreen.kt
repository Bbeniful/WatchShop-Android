package com.bbeniful.presentation

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.AnchoredDraggableState
import androidx.compose.foundation.gestures.DraggableAnchors
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.anchoredDraggable
import androidx.compose.foundation.gestures.animateTo
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import com.bbeniful.domian.model.Watch
import com.bbeniful.feature.basket.impl.presentation.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun BasketScreen(
    viewModel: BasketViewModel = hiltViewModel(),
    onWatchClicked: (Watch) -> Unit
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        when (uiState) {
            is BasketUIState.Idle -> {}
            is BasketUIState.EmptyList -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(bottom = 20.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = "The basket is empty.")
                }
            }

            is BasketUIState.Success -> {
                val data = uiState as BasketUIState.Success
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(bottom = 20.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    LazyColumn(
                        modifier =
                            Modifier.padding(horizontal = 40.dp)
                    ) {
                        item {
                            Text(
                                text = "Items:",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.height(30.dp))
                        }
                        items(data.basket?.items ?: emptyList()) { watch ->
                            WatchItemSwipeReveal(
                                watch = watch,
                                onDeleteClicked = {
                                    viewModel.setIntent(BasketIntent.RemoveItem(watch))
                                },
                                onWatchClicked = onWatchClicked
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(
                            space = 5.dp,
                            alignment = Alignment.End
                        ),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            modifier = Modifier,
                            textAlign = TextAlign.Center,
                            text = "Pay:",
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Bold
                        )
                        IconButton(
                            onClick = {}, modifier = Modifier
                                .width(200.dp)
                                .padding(22.dp),
                            shape = RoundedCornerShape(20.dp),
                            colors = IconButtonDefaults.iconButtonColors(
                                containerColor = Color.Blue.copy(alpha = 0.6f)
                            )
                        ) {
                            Text(
                                modifier = Modifier
                                    .fillMaxWidth(),
                                textAlign = TextAlign.Center,
                                text = "${data.totalPrice}",
                                fontSize = 30.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            is BasketUIState.Error -> {}
            is BasketUIState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
        }
    }
}

internal enum class RevealState { Closed, Open }

@OptIn(ExperimentalFoundationApi::class)
@Composable
internal fun WatchItemSwipeReveal(
    watch: Watch,
    onWatchClicked: (Watch) -> Unit,
    onDeleteClicked: (Watch) -> Unit
) {
    val scope = rememberCoroutineScope()

    val actionWidth = 88.dp
    val actionWidthPx = with(LocalDensity.current) { actionWidth.toPx() }

    val state = remember {
        AnchoredDraggableState(
            initialValue = RevealState.Closed
        )
    }

    LaunchedEffect(actionWidthPx) {
        state.updateAnchors(
            DraggableAnchors {
                RevealState.Closed at 0f
                RevealState.Open at -actionWidthPx
            }
        )
    }

    val bgColor by animateColorAsState(
        if (state.currentValue == RevealState.Open || state.targetValue == RevealState.Open) Color.Red
        else Color(0xFFFFEAEA)
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
    ) {
        Row(
            modifier = Modifier
                .matchParentSize()
                .background(bgColor)
                .padding(end = 16.dp),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                modifier = Modifier.size(actionWidth),
                onClick = {
                    onDeleteClicked(watch)
                    scope.launch { state.animateTo(RevealState.Closed) }
                }
            ) {
                Icon(
                    painter = painterResource(R.drawable.outline_delete_24),
                    contentDescription = "Delete",
                    tint = Color.White
                )
            }
        }

        val safeOffsetPx = state.offset.let { if (it.isFinite()) it else 0f }

        Box(
            modifier = Modifier
                .offset { IntOffset(safeOffsetPx.roundToInt(), 0) }
                .anchoredDraggable(
                    state = state,
                    orientation = Orientation.Horizontal
                )
                .background(MaterialTheme.colorScheme.surface)
        ) {
            WatchItemContent(
                watch = watch,
                onWatchClicked = {
                    scope.launch {
                        state.hideOrElse(scope = scope) {
                            onWatchClicked(watch)
                        }
                        /*if (state.currentValue == RevealState.Open) {
                            state.animateTo(RevealState.Closed)
                        } else {
                        }*/
                    }
                }
            )
        }
    }
}

internal fun AnchoredDraggableState<RevealState>.hideOrElse(
    scope: CoroutineScope,
    block: () -> Unit
) {
    scope.launch {
        if (this@hideOrElse.currentValue == RevealState.Open) {
            this@hideOrElse.animateTo(RevealState.Closed)
        } else {
            block()
        }
    }

}

@Composable
private fun WatchItemContent(
    watch: Watch,
    onWatchClicked: (Watch) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color.LightGray, RoundedCornerShape(20.dp))
            .clickable { onWatchClicked(watch) }
            .padding(22.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                modifier = Modifier.clip(RoundedCornerShape(20.dp)),
                model = ImageRequest.Builder(LocalContext.current)
                    .data(watch.imageRes)
                    .size(180)
                    .build(),
                contentScale = ContentScale.FillBounds,
                contentDescription = null
            )

            Column(modifier = Modifier.padding(start = 20.dp)) {
                Text(watch.name, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                Text("${watch.price}", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}