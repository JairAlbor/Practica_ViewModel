package com.example.dessertclicker

import com.example.dessertclicker.data.Datasource

/**
 * Data class que representa el estado de la UI en un momento del juego.
 * Es solo un contenedor de datos, no tiene lógica.
 */
data class GameUiState(
   val revenue: Int = 0,
   val dessertsSold: Int = 0,
   val currentDessertPrice: Int = Datasource.dessertList.first().price,
   val currentDessertImageId: Int = Datasource.dessertList.first().imageId
)
