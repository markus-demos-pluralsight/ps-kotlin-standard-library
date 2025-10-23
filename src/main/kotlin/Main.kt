package com.pluralsight.carvedRockInventory

import java.util.Locale.getDefault

const val PROCESSING_FOLDER = "processing"
var overwriteFiles = false
var overwriteFolders = false

fun main() {
    println("Carved Rock Inventory")
    showConfiguration()
    var option = showMenu()
    while (option != 0) {
        when (option) {
            1 -> {
                val result = loadFile("inventory.csv")
                if (result.success) {
                    result.payload.map {
                        println(it)
                    }
                }
            }

            2 -> {
                val loadResult = loadFile("inventory.csv")
                if (loadResult.success) {
                    checkForFolder(PROCESSING_FOLDER)
                    val fileResult =
                        writeItemsToFile(
                            PROCESSING_FOLDER,
                            "raw-data.txt",
                            loadResult.payload,
                            overwriteFiles
                        )
                    if (!fileResult.success) {
                        println(fileResult.errorMessage)
                    }
                } else {
                    println(loadResult.errorMessage)
                }
            }

            3 -> {
                val loadResult = loadFile("inventory.csv")
                if (loadResult.success) {
                    checkForFolder(PROCESSING_FOLDER)
                    val groupedItems = groupItemsByCategory(loadResult.payload)
                    for (group in groupedItems) {
                        with(group) {
                            val fileResult =
                                writeItemsToFile(
                                    PROCESSING_FOLDER,
                                    "category-${key.replace(" ", "-")}.txt",
                                    value,
                                    overwriteFiles
                                )
                            if (!fileResult.success) {
                                println(fileResult.errorMessage)
                            }
                        }
                    }
                }
            }

            4 -> {
                val loadResult = loadFile("inventory.csv")
                if (loadResult.success) {
                    val items = loadResult.payload
                    val categories = getCategories(items)

                    println("Select a category:")

                    for (i in categories.indices) {
                        println("$i. ${categories[i]}")
                    }

                    val input = readlnOrNull()
                    if (input != null) {
                        val option = input.toIntOrNull()
                        if (option != null) {
                            val selectedCategory = categories[option]
                            val filteredItems = filterItemsByCategory(items, selectedCategory)
                            checkForFolder(PROCESSING_FOLDER)
                            val fileResult =
                                writeItemsToFile(
                                    PROCESSING_FOLDER,
                                    "category-$selectedCategory.txt",
                                    filteredItems,
                                    overwriteFiles
                                )
                            if (!fileResult.success) {
                                println(fileResult.errorMessage)
                            }
                        }
                    }
                } else {
                    println(loadResult.errorMessage)
                }
            }

            5 -> {
                val folderName = "transfer"
                checkForFolder(folderName)
                val result = moveFiles(PROCESSING_FOLDER, folderName, overwriteFiles)
                if (!result.success) {
                    println(result.errorMessage)
                }

            }

            9 -> showConfiguration()
        }
        option = showMenu()
    }

}

fun checkForFolder(folderName: String) {
    val folderCheck = checkIfFolderExists(folderName)
    if (folderCheck.success && folderCheck.payload) {
        println("SUCCESS: $folderName already exists")
    } else {
        val result = createOutputFolder(folderName, overwriteFolders)
        if (!result.success) {
            println(result.errorMessage)
        }
    }

}

fun showConfiguration() {
    println("Overwrite files? (Y/N)")
    var input = readlnOrNull()
    if (input != null) {
        overwriteFiles = input.lowercase(getDefault()).equals("y", true)
    }
    println("Overwrite folders? (Y/N)")
    input = readlnOrNull()
    if (input != null) {
        overwriteFolders = input.lowercase(getDefault()).equals("y", true)
    }
}

fun showMenu(): Int {
    println("Select an action:")
    println("1. Display data in console")
    println("2. Export raw data")
    println("3. Export data grouped by category")
    println("4. Export data for a single category")
    println("5. Prepare data for transfer")
    println("9. Change overwrite preferences")
    println("0. Exit")
    val input = readlnOrNull()
    if (input != null) {
        val option = input.toIntOrNull()
        if (option != null) {
            return option
        }
    }
    return showMenu()
}