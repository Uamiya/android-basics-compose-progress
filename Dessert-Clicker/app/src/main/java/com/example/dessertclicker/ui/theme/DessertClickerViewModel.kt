package com.example.dessertclicker.ui.theme


import androidx.lifecycle.ViewModel
import com.example.dessertclicker.data.Datasource
import com.example.dessertclicker.model.Dessert
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update


// Состояние экрана: сколько потрачено и сколько сделано круток
data class WishUiState(
    val primogemsSpent: Int = 0,
    val wishesPulled: Int = 0
)

class DessertClickerViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(WishUiState())
    val uiState: StateFlow<WishUiState> = _uiState.asStateFlow()

    // Цена одной молитвы
    private val wishPrice = 160

    fun onWishClicked() {
        _uiState.update { currentState ->
            currentState.copy(
                primogemsSpent = currentState.primogemsSpent + wishPrice,
                wishesPulled = currentState.wishesPulled + 1
            )
        }
    }
}
//// Класс, который хранит всё состояние экрана
//data class DessertUiState(
//    val revenue: Int = 0,
//    val dessertsSold: Int = 0,
//    val currentDessertImageId: Int = Datasource.dessertList.first().imageId,
//    val currentDessertPrice: Int = Datasource.dessertList.first().price
//)
//
//class DessertClickerViewModel : ViewModel() {
//    // Внутреннее изменяемое состояние
//    private val _uiState = MutableStateFlow(DessertUiState())
//    // Внешнее состояние только для чтения (для UI)
//    val uiState: StateFlow<DessertUiState> = _uiState.asStateFlow()
//
//    private val desserts = Datasource.dessertList
//
//    // Логика, которая срабатывает при клике на пирожное
//    fun onDessertClicked() {
//        _uiState.update { currentState ->
//            val newRevenue = currentState.revenue + currentState.currentDessertPrice
//            val newDessertsSold = currentState.dessertsSold + 1
//            val dessertToShow = determineDessertToShow(desserts, newDessertsSold)
//
//            currentState.copy(
//                revenue = newRevenue,
//                dessertsSold = newDessertsSold,
//                currentDessertImageId = dessertToShow.imageId,
//                currentDessertPrice = dessertToShow.price
//            )
//        }
//    }
//
//    // Вспомогательная функция для выбора следующего пирожного
//    private fun determineDessertToShow(desserts: List<Dessert>, dessertsSold: Int): Dessert {
//        var dessertToShow = desserts.first()
//        for (dessert in desserts) {
//            if (dessertsSold >= dessert.startProductionAmount) {
//                dessertToShow = dessert
//            } else {
//                break
//            }
//        }
//        return dessertToShow
//    }
//}