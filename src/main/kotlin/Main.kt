package com.pluralsight.carvedRockInventory

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println("Carved Rock Inventory")
    var option = showMenu()
    while (option != 5) {
        when (option) {
            1 -> {
                // TODO: implement data in console
            }

            2 -> {
                // TODO: implement raw data export
            }

            3 -> {
                // TODO: implement data by product export
            }

            4 -> {
                // TODO: implement data by category export
            }
        }
        option = showMenu()
    }


}

fun showMenu(): Int {
    println("Select an action:")
    println("1. Display data in console")
    println("2. Export raw data")
    println("3. Export data by product")
    println("4. Export data by category")
    println("5. Exit")
    val input = readlnOrNull()
    if (input != null) {
        val option = input.toIntOrNull()
        if (option != null) {
            return option
        }
    }
    return showMenu()
}