package com.bbeniful.presentation

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun BasketScreen(
    viewModel: BasketViewModel = hiltViewModel()
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(modifier = Modifier.fillMaxSize()) {
        when (uiState) {
            is BasketUIState.Idle -> {}
            is BasketUIState.Success -> {
                val data = uiState as BasketUIState.Success
                Column() {
                    LazyColumn() {
                        items(data.basket?.items ?: emptyList()) { item ->
                            Text(
                                modifier = Modifier.pointerInput(Unit) {
                                    detectTapGestures(
                                        onLongPress = {
                                            viewModel.setIntent(BasketIntent.RemoveItem(item))
                                        }
                                    )
                                },
                                text = item.name
                            )
                        }
                    }

                    Text(
                        text = "${data.totalPrice}",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            is BasketUIState.Error -> {}
        }
    }
}