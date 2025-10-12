package com.pluralsight.carvedRockInventory

import kotlinx.datetime.LocalDate

data class InventoryItem(
    val productName: String,
    val quantity: Int,
    val arrivalDate: LocalDate,
    val manufacturer: String,
    val category: String
)

data class FileOperation<T>(
    val success: Boolean,
    val payload: T,
    val errorMessage: String = ""
)