package com.pluralsight.carvedRockInventory

fun getCategories(items: List<InventoryItem>): List<String> {
    val categoryList = items.map { it.category }
    val sortedCategoryList = categoryList.sorted()
    return sortedCategoryList.distinct()
}

fun filterItemsByCategory(items: List<InventoryItem>, category: String): List<InventoryItem> {
    return items.filter { it.category == category }
}

fun groupItemsByCategory(items: List<InventoryItem>): Map<String, List<InventoryItem>> {
    return items.groupBy { it.category }
}