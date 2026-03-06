package com.mbg.pricetracker.ui.common.navhost

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.mbg.pricetracker.ui.routes.FeedRoute
import com.mbg.pricetracker.ui.routes.SymbolDetailRoute
import com.mbg.pricetracker.ui.routes.feedDestination
import com.mbg.pricetracker.ui.routes.symbolDetailDestination

@Composable
fun AppNavHost(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = FeedRoute
    ) {
        feedDestination(
            navigateToDetail = {
                navController.navigate(
                    route = SymbolDetailRoute(
                        symbol = it.symbol,
                        price = it.price
                    )
                )
            }
        )
        symbolDetailDestination(
            navigateBack = {
                navController.navigateUp()
            }
        )
    }
}