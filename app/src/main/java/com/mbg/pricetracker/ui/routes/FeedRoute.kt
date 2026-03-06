package com.mbg.pricetracker.ui.routes

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.mbg.pricetracker.domain.feed.model.Stock
import com.mbg.pricetracker.ui.screens.feed.FeedScreen
import com.mbg.pricetracker.ui.screens.feed.FeedViewModel
import kotlinx.serialization.Serializable

@Serializable
data object FeedRoute

fun NavGraphBuilder.feedDestination(
    navigateToDetail: (Stock) -> Unit
) {
    composable<FeedRoute> {
        val viewModel = hiltViewModel<FeedViewModel>()
        val uiState by viewModel.uiState.collectAsState()

        FeedScreen(
            uiState = uiState,
            event = viewModel.event,
            onConnect = viewModel::onConnect,
            onStart = viewModel::onStart,
            onStop = viewModel::onStop,
            onBackPressed = viewModel::onBackPressed,
            onItemClick = viewModel::onItemClick,
            navigateToDetail = navigateToDetail
        )
    }
}