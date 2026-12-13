package com.example.lunchtray

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

// Класс для описания одного блюда
data class MenuItem(val name: String, val description: String, val price: Double)

// Списки наших блюд
object MenuData {
    val entrees = listOf(
        MenuItem("Cauliflower", "Whole cauliflower, brined, roasted.", 7.00),
        MenuItem("Three Bean Chili", "Black beans, red beans, kidney beans.", 4.00),
        MenuItem("Mushroom Pasta", "Penne pasta, mushrooms, basil.", 5.50)
    )
    val sideDishes = listOf(
        MenuItem("Summer Salad", "Heirloom tomatoes, butter lettuce.", 2.50),
        MenuItem("Butternut Squash Soup", "Roasted butternut squash.", 3.00),
        MenuItem("Coconut Rice", "Rice, coconut milk, lime.", 1.50)
    )
    val accompaniments = listOf(
        MenuItem("Lunch Roll", "Fresh baked roll made in house.", 0.50),
        MenuItem("Mixed Berries", "Strawberries, blueberries, raspberries.", 1.00)
    )
}

class LunchViewModel : ViewModel() {
    // Выбор пользователя (по умолчанию пусто)
    var entree by mutableStateOf<MenuItem?>(null)
    var sideDish by mutableStateOf<MenuItem?>(null)
    var accompaniment by mutableStateOf<MenuItem?>(null)

    // Подсчет итоговой суммы
    fun getSubtotal(): Double {
        return (entree?.price ?: 0.0) + (sideDish?.price ?: 0.0) + (accompaniment?.price ?: 0.0)
    }

    fun getTax(): Double = getSubtotal() * 0.08 // Налог 8%

    fun getTotal(): Double = getSubtotal() + getTax()

    // Очистка заказа (при нажатии Отмена или Отправить)
    fun resetOrder() {
        entree = null
        sideDish = null
        accompaniment = null
    }
}