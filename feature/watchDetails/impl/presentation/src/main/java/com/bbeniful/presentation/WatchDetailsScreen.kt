package com.bbeniful.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.bbeniful.domian.model.Watch

@Composable
fun WatchDetailsScreen(
    watch: Watch,
    viewModel: WatchDetailsViewModel = hiltViewModel<WatchDetailsViewModel, WatchDetailsViewModel.Factory>(
        creationCallback = { factory -> factory.create(watch) }
    )
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Text(text = watch.name)

        if (uiState.isAlreadyInBasket) {
            Text(text = "Already in basket")
        } else {
            Button(onClick = {
                viewModel.setIntent(WatchDetailsIntent.AddToBasket(watch))
            }) {
                Text(text = "Add to basket")
            }
        }
    }
}