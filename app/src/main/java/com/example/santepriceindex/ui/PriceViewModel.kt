package com.example.santepriceindex.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.santepriceindex.data.MandiItem
import com.example.santepriceindex.data.PriceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PriceViewModel : ViewModel() {
    private val repository = PriceRepository()
    private val _items = MutableStateFlow<List<MandiItem>>(emptyList())
    val items: StateFlow<List<MandiItem>> = _items.asStateFlow()

    init {
        refreshPrices()
    }

    fun refreshPrices() {
        viewModelScope.launch {
            repository.getDailyMandiPrices().collect {
                _items.value = it
            }
        }
    }
}
