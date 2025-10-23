package com.pluralsight.carvedRockInventory

import kotlinx.datetime.LocalDate
import kotlinx.datetime.format
import kotlinx.datetime.format.char

data class InventoryItem(
    val productName: String,
    val quantity: Int,
    val arrivalDate: LocalDate,
    val manufacturer: String,
    val category: String
) {
    private val dateFormat = LocalDate.Format {
        monthNumber()
        char('/')
        day()
        char('/')
        year()
    }

    override fun toString() =
        "Received $quantity $productName from $manufacturer on ${arrivalDate.format(dateFormat)}"
}

data class FileOperation<T>(
    val success: Boolean,
    val payload: T,
    val errorMessage: String = ""
)