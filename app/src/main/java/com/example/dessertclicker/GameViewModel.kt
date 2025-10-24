package com.example.dessertclicker

import androidx.lifecycle.ViewModel
import com.example.dessertclicker.data.Datasource
import com.example.dessertclicker.model.Dessert
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * El ViewModel que contiene la lógica y el estado del juego.
 */
class GameViewModel : ViewModel() {

    // 1. El estado del juego. Usa la `data class` GameUiState.
    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    /**
     * Esta función se llama cuando el usuario hace clic en el postre.
     * Contiene la lógica para actualizar el estado.
     */
    fun onDessertClicked() {
        _uiState.update { currentState ->
            val newRevenue = currentState.revenue + currentState.currentDessertPrice
            val newDessertsSold = currentState.dessertsSold + 1
            val dessertToShow = determineDessertToShow(newDessertsSold)

            // Usamos la función copy() de la data class para crear un nuevo estado
            currentState.copy(
                revenue = newRevenue,
                dessertsSold = newDessertsSold,
                currentDessertImageId = dessertToShow.imageId,
                currentDessertPrice = dessertToShow.price
            )
        }
    }

    /**
     * Lógica interna para decidir qué postre mostrar a continuación.
     */
    private fun determineDessertToShow(dessertsSold: Int): Dessert {
        var dessertToShow = Datasource.dessertList.first()
        for (dessert in Datasource.dessertList) {
            if (dessertsSold >= dessert.startProductionAmount) {
                dessertToShow = dessert
            } else {
                // La lista está ordenada, así que podemos salir del bucle.
                break
            }
        }
        return dessertToShow
    }
}
