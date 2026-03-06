package com.mbg.pricetracker.ui.screens.feed

import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.mbg.pricetracker.R
import com.mbg.pricetracker.domain.feed.model.Stock
import com.mbg.pricetracker.ui.designsystem.theme.PriceTrackerTheme
import kotlinx.coroutines.flow.SharedFlow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedScreen(
    uiState: FeedViewModel.UiState,
    event: SharedFlow<FeedViewModel.Event>,
    onConnect: () -> Unit,
    onStart: () -> Unit,
    onStop: () -> Unit,
    onBackPressed: () -> Unit,
    onItemClick: (Stock) -> Unit,
    navigateToDetail: (Stock) -> Unit
) {
    val activity = LocalActivity.current

    LaunchedEffect(Unit) {
        onConnect()
        event.collect {
            when (it) {
                is FeedViewModel.Event.SymbolDetailNavigation -> navigateToDetail(it.stock)
                is FeedViewModel.Event.Exit -> activity?.finish()
            }
        }
    }

    BackHandler {
        onBackPressed()
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                modifier = Modifier.padding(horizontal = 16.dp),
                title = { },
                navigationIcon = {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_indicator),
                        tint = when (uiState.connected) {
                            true -> Color.Green
                            false -> Color.Red
                        },
                        contentDescription = null
                    )
                },
                actions = {
                    Button(
                        onClick = onStart,
                        enabled = !uiState.tracking,
                        colors = ButtonDefaults.buttonColors().copy(
                            containerColor = PriceTrackerTheme.colors.primary,
                            disabledContainerColor = Color.LightGray
                        )
                    ) {
                        Text(
                            text = "Start",
                            style = PriceTrackerTheme.typography.bodyLarge
                        )
                    }
                    Spacer(Modifier.width(8.dp))
                    Button(
                        onClick = onStop,
                        enabled = uiState.tracking,
                        colors = ButtonDefaults.buttonColors().copy(
                            containerColor = PriceTrackerTheme.colors.primary,
                            disabledContainerColor = Color.LightGray
                        )
                    ) {
                        Text(
                            text = "Stop",
                            style = PriceTrackerTheme.typography.bodyLarge
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(color = PriceTrackerTheme.colors.surface)
                .padding(horizontal = 16.dp)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
            ) {
                items(
                    items = uiState.stocks,
                    key = { it.symbol }
                ) {
                    StockItem(
                        stock = it,
                        onItemClick = onItemClick
                    )
                }
            }
        }
    }
}