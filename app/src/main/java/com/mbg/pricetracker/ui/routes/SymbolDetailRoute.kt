package com.mbg.pricetracker.ui.routes

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.mbg.pricetracker.ui.screens.detail.SymbolDetailScreen
import com.mbg.pricetracker.ui.screens.detail.SymbolDetailViewModel
import kotlinx.serialization.Serializable

@Serializable
data class SymbolDetailRoute(val symbol: String, val price: Double)

fun NavGraphBuilder.symbolDetailDestination(
    navigateBack: () -> Unit
) {
    composable<SymbolDetailRoute> {
        val viewModel = hiltViewModel<SymbolDetailViewModel>()
        val uiState: SymbolDetailViewModel.UiState by viewModel.uiState.collectAsState()

        SymbolDetailScreen(
            uiState = uiState,
            onStart = viewModel::onStart,
            navigateBack = navigateBack
        )
    }
}