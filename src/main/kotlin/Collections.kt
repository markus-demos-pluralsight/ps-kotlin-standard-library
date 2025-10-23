package com.pluralsight.carvedRockInventory

fun getCategories(items: List<InventoryItem>) = items.map { it.category }.sorted().distinct()

fun filterItemsByCategory(items: List<InventoryItem>, category: String) = items.filter { it.category == category }

fun groupItemsByCategory(items: List<InventoryItem>) = items.groupBy { it.category }