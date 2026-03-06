package com.mbg.pricetracker.ui.screens.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.mbg.pricetracker.domain.detail.usecase.GetSymbolDetailUseCase
import com.mbg.pricetracker.domain.detail.usecase.SendSymbolFeedUseCase
import com.mbg.pricetracker.domain.feed.model.Stock
import com.mbg.pricetracker.ui.routes.SymbolDetailRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SymbolDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getSymbolDetailUseCase: GetSymbolDetailUseCase,
    private val sendSymbolFeedUseCase: SendSymbolFeedUseCase
) : ViewModel() {

    private val stock = Stock(
        symbol = savedStateHandle.toRoute<SymbolDetailRoute>().symbol,
        price = savedStateHandle.toRoute<SymbolDetailRoute>().price
    )
    private val _uiState = MutableStateFlow(UiState(stock = stock))
    val uiState = _uiState.asStateFlow()

    private val exceptionHandler = CoroutineExceptionHandler { _, throwable -> }

    fun onStart() {
        observe()
        viewModelScope.launch(exceptionHandler) {
            while (true) {
                sendSymbolFeedUseCase.invoke(symbol = stock.symbol)
                delay(2000)
            }
        }
    }

    private fun observe() {
        viewModelScope.launch(exceptionHandler) {
            getSymbolDetailUseCase.invoke().collect {
                it?.let { stock ->
                    _uiState.update { state ->
                        state.copy(
                            stock = uiState.value.stock.copy(
                                price = stock.price,
                                diffPrice = stock.price - uiState.value.stock.price
                            )
                        )
                    }
                }
            }
        }
    }

    data class UiState(
        val stock: Stock
    )
}