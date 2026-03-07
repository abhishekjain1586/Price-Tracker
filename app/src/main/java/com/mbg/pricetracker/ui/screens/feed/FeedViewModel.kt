package com.mbg.pricetracker.ui.screens.feed

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mbg.pricetracker.domain.common.usecase.ConnectUseCase
import com.mbg.pricetracker.domain.common.usecase.DisconnectUseCase
import com.mbg.pricetracker.domain.feed.model.Stock
import com.mbg.pricetracker.domain.feed.usecase.GetFeedUseCase
import com.mbg.pricetracker.domain.feed.usecase.SendFeedUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FeedViewModel @Inject constructor(
    private val connectUseCase: ConnectUseCase,
    private val getFeedUseCase: GetFeedUseCase,
    private val sendFeedUseCase: SendFeedUseCase,
    private val disconnectUseCase: DisconnectUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState>(UiState())
    val uiState = _uiState.asStateFlow()

    private val _event = MutableSharedFlow<Event>()
    val event = _event.asSharedFlow()

    private var observerJob: Job? = null
    private var feedJob: Job? = null

    private val exceptionHandler = CoroutineExceptionHandler { _, throwable ->
        _uiState.update { it.copy(connected = false, tracking = false) }
    }

    init {
        onConnect()
    }

    fun onConnect() {
        viewModelScope.launch(exceptionHandler) {
            connectUseCase.invoke()
            _uiState.update { state -> state.copy(connected = true) }
        }
    }

    fun onStart() {
        if (!uiState.value.connected) {
            onConnect()
        }

        observe()

        feedJob = viewModelScope.launch(exceptionHandler) {
            _uiState.update { state -> state.copy(tracking = true) }
            while (uiState.value.tracking) {
                sendFeedUseCase.invoke()
                delay(2000)
            }
        }
    }

    private fun observe() {
        observerJob = viewModelScope.launch(exceptionHandler) {
            getFeedUseCase.invoke().collect { newLst ->
                _uiState.update { state ->
                    val updatedLst = when (uiState.value.stocks.size) {
                        0 -> newLst
                        else -> uiState.value.stocks.mapIndexed { index, oldStock ->
                            oldStock.copy(
                                price = newLst[index].price,
                                diffPrice = newLst[index].price - oldStock.price
                            )
                        }
                    }

                    state.copy(stocks = updatedLst)
                }
            }
        }
    }

    fun onStop() {
        feedJob?.cancel()
        observerJob?.cancel()
        _uiState.update { it.copy(tracking = false) }
    }

    fun onItemClick(stock: Stock) {
        onStop()
        viewModelScope.launch {
            _event.emit(Event.SymbolDetailNavigation(stock = stock))
        }
    }

    fun onBackPressed() {
        viewModelScope.launch {
            onStop()
            disconnectUseCase.invoke()
            _uiState.update { it.copy(connected = false, tracking = false) }
            _event.emit(Event.Exit)
        }
    }

    data class UiState(
        val connected: Boolean = false,
        val tracking: Boolean = false,
        val stocks: List<Stock> = listOf()
    )

    sealed class Event {
        data class SymbolDetailNavigation(val stock: Stock) : Event()
        data object Exit : Event()
    }
}