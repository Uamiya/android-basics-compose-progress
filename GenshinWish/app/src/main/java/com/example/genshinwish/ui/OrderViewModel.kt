package com.example.genshinwish.ui

import androidx.lifecycle.ViewModel
import com.example.genshinwish.data.OrderUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

// Стоимость одной молитвы в примогемах
private const val PRICE_PER_WISH = 160

class OrderViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(OrderUiState(pickupOptions = pickupOptions()))
    val uiState: StateFlow<OrderUiState> = _uiState.asStateFlow()

    // При выборе количества (1 или 10) обновляем и цену
    fun setQuantity(numberWishes: Int) {
        _uiState.update { currentState ->
            currentState.copy(
                quantity = numberWishes,
                price = calculatePrice(numberWishes) // Передаем ПРАВИЛЬНОЕ количество
            )
        }
    }

    // Выбор баннера (вкуса)
    fun setFlavor(desiredFlavor: String) {
        _uiState.update { currentState ->
            currentState.copy(flavor = desiredFlavor)
        }
    }

    // Выбор времени
    fun setDate(pickupDate: String) {
        _uiState.update { currentState ->
            currentState.copy(
                date = pickupDate
                // Цена от времени в Геншине не меняется, поэтому пересчитывать не нужно
            )
        }
    }

    fun resetOrder() {
        _uiState.value = OrderUiState(pickupOptions = pickupOptions())
    }

    // Правильный расчет цены
    private fun calculatePrice(quantity: Int): String {
        val calculatedPrice = quantity * PRICE_PER_WISH
        // Возвращаем просто число в виде строки (например, "160" или "1600"), без знаков доллара
        return calculatedPrice.toString()
    }

    // Список времени для "ритуала" (оставил старую логику генерации дней/дат)
    private fun pickupOptions(): List<String> {
        val dateOptions = mutableListOf<String>()
        val formatter = SimpleDateFormat("HH:mm", Locale.getDefault())
        // Для Геншина можем сделать варианты времени
        dateOptions.add("Morning (06:00)")
        dateOptions.add("Afternoon (12:00)")
        dateOptions.add("Evening (18:00)")
        dateOptions.add("3 AM Magic Hour (03:00)")
        return dateOptions
    }
}