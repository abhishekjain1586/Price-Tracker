package com.mbg.pricetracker.ui.screens.feed

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.mbg.pricetracker.R
import com.mbg.pricetracker.domain.feed.model.Stock
import com.mbg.pricetracker.ui.designsystem.theme.PriceTrackerTheme

@Composable
fun StockItem(
    modifier: Modifier = Modifier,
    stock: Stock,
    onItemClick: (Stock) -> Unit
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 8.dp)
            .background(color = Color.LightGray)
            .clickable(onClick = { onItemClick(stock) })
            .padding(horizontal = 8.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = stock.symbol,
                style = PriceTrackerTheme.typography.bodyLarge,
                color = PriceTrackerTheme.colors.onSurface
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = "${stock.price}",
                style = PriceTrackerTheme.typography.titleLarge,
                color = when {
                    stock.diffPrice == null -> PriceTrackerTheme.colors.onSurface
                    stock.diffPrice > 0 -> Color.Green
                    else -> Color.Red
                }
            )
        }
        if (stock.diffPrice != null) {
            val isHigh = stock.diffPrice > 0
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