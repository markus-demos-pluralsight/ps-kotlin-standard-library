package com.pluralsight.carvedRockInventory

import kotlinx.datetime.LocalDate
import java.nio.charset.Charset
import kotlin.io.path.Path
import kotlin.io.path.readLines
import kotlin.io.path.writeLines

const val ROOT_FOLDER = "data"
const val INPUT_PATH = "$ROOT_FOLDER/input"
const val OUTPUT_PATH = "$ROOT_FOLDER/output"

fun loadFile(fileName: String): FileOperation<List<InventoryItem>> {
    val file = Path(INPUT_PATH, fileName)
    val lines = file.readLines()
    val items = lines.drop(1).map { line ->
        val (productName, quantity, arrivalDate, manufacturer, category) =
            line.split(",").map { it.trim() }
        InventoryItem(
            productName,
            quantity.toInt(),
            LocalDate.parse(arrivalDate),
            manufacturer,
            category
            )
        }
    println("SUCCESS: Loaded ${items.size} items")
    return FileOperation(
        true,
        items
        )

}

fun writeItemsToFile(
    fileName: String,
    items: List<InventoryItem>
    ): FileOperation<Unit> {
    try {
        val file = Path("$OUTPUT_PATH/$fileName")
        file.writeLines(items.map { it.toString() }, Charset.defaultCharset())
        println("SUCCESS: Wrote ${items.size} items to $fileName")
        return FileOperation(true, Unit)
    } catch (e: Exception) {
        return FileOperation(false, Unit, "FAILED: $e")
        }
}