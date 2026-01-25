package com.bbeniful.presentation

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import com.bbeniful.domian.model.Watch
import com.bbeniful.feature.watches.presentation.R
import com.google.android.material.progressindicator.CircularProgressIndicator

@Composable
fun WatchesScreen(
    viewModel: WatchesViewModel = hiltViewModel(),
    onWatchClicked: (Watch) -> Unit
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    WatchesContent(
        uiState = uiState,
        onWatchClicked = onWatchClicked
    )
}

@Composable
fun WatchesContent(
    uiState: WatchesUIState,
    onWatchClicked: (Watch) -> Unit
) {
    when (uiState) {
        is WatchesUIState.Error -> ErrorContent()
        is WatchesUIState.Loading -> LoadingContent()
        is WatchesUIState.Success -> SuccessContent(
            watches = uiState.watches,
            onWatchClicked = onWatchClicked
        )
    }
}

@Composable
internal fun SuccessContent(
    watches: List<WatchUIItem>,
    onWatchClicked: (Watch) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp),
        verticalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        items(watches) { item ->
            WatchItem(
                watch = item.watch,
                isInBasket = item.isInBasket,
                onWatchClicked = onWatchClicked
            )
        }
    }
}

@Composable
internal fun WatchItem(
    watch: Watch,
    isInBasket: Boolean = false,
    onWatchClicked: (Watch) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(width = 1.dp, color = Color.LightGray, shape = RoundedCornerShape(20.dp))
            .clickable {
                onWatchClicked(watch)
            }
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

            Column(
                modifier = Modifier
                    .padding(start = 20.dp)
            ) {
                Text(text = watch.name, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                Text(text = "${watch.price}", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(
                modifier = Modifier.weight(1f)
            )

            if (isInBasket) {
                Icon(
                    modifier = Modifier.size(40.dp),
                    painter = painterResource(R.drawable.outline_check_24),
                    contentDescription = null,
                    tint = Color.Green
                )
            }
        }
    }
}

@Composable
internal fun LoadingContent() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
internal fun ErrorContent() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Something went wrong",
            fontSize = 22.sp,
            color = Color.Red
        )
    }
}