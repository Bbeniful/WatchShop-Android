package com.bbeniful.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.bbeniful.domian.model.Watch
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
    watches: List<Watch>,
    onWatchClicked: (Watch) -> Unit
) {
    LazyColumn() {
        items(watches) { item ->
            WatchItem(watch = item, onWatchClicked = onWatchClicked)
        }
    }
}

@Composable
internal fun WatchItem(
    watch: Watch,
    onWatchClicked: (Watch) -> Unit
) {
    Column(
        modifier = Modifier.clickable {
            onWatchClicked(watch)
        }
    ) {
        Text(
            text = watch.name,
            fontSize = 18.sp
        )
        Text(
            text = "${watch.price}",
            fontSize = 22.sp, fontWeight = FontWeight.Bold
        )
        HorizontalDivider(
            thickness = 0.5.dp,
            color = Color.DarkGray
        )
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