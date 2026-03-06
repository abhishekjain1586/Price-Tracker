package com.mbg.pricetracker.ui.screens.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.mbg.pricetracker.R
import com.mbg.pricetracker.ui.designsystem.theme.PriceTrackerTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SymbolDetailScreen(
    uiState: SymbolDetailViewModel.UiState,
    onStart: () -> Unit,
    navigateBack: () -> Unit
) {
    LaunchedEffect(Unit) {
        onStart()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier.padding(horizontal = 16.dp),
                title = {
                    Text(
                        text = uiState.stock.symbol,
                        style = PriceTrackerTheme.typography.titleLarge
                    )
                },
                navigationIcon = {
                    Icon(
                        modifier = Modifier
                            .clickable(onClick = navigateBack)
                            .padding(end = 8.dp),
                        painter = painterResource(id = R.drawable.ic_back),
                        contentDescription = null
                    )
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
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        modifier = Modifier.padding(all = 8.dp),
                        text = "Symbol: ${uiState.stock.symbol}",
                        style = PriceTrackerTheme.typography.bodyLarge,
                        color = PriceTrackerTheme.colors.onSurface
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        modifier = Modifier.padding(all = 8.dp),
                        text = "Price: ${uiState.stock.price}",
                        style = PriceTrackerTheme.typography.bodyLarge,
                        color = when {
                            uiState.stock.diffPrice == null -> PriceTrackerTheme.colors.onSurface
                            uiState.stock.diffPrice > 0 -> Color.Green
                            else -> Color.Red
                        }
                    )
                }

                if (uiState.stock.diffPrice != null) {
                    val isHigh = uiState.stock.diffPrice > 0
                    Icon(
                        painter = painterResource(
                            id = when (isHigh) {
                                true -> R.drawable.ic_arrow_up
                                false -> R.drawable.ic_arrow_down
                            }
                        ),
                        tint = when (isHigh) {
                            true -> Color.Green
                            false -> Color.Red
                        },
                        contentDescription = null
                    )
                }
            }
        }
    }
}