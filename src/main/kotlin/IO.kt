package com.pluralsight.carvedRockInventory

import kotlinx.datetime.LocalDate
import java.nio.charset.Charset
import java.nio.file.Files
import java.nio.file.Paths
import java.nio.file.StandardCopyOption
import java.nio.file.StandardOpenOption
import kotlin.io.path.*
import kotlin.time.measureTime
import kotlin.time.measureTimedValue

const val ROOT_FOLDER = "data"
const val INPUT_PATH = "$ROOT_FOLDER/input"
const val OUTPUT_PATH = "$ROOT_FOLDER/output"

fun loadFile(fileName: String): FileOperation<List<InventoryItem>> {
    val (items, timeTaken) = measureTimedValue {
        val file = Path(INPUT_PATH, fileName)
        val lines = file.readLines()
        lines.drop(1).map { line ->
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
    }
    println("SUCCESS: Loaded ${items.size} items in $timeTaken")
    return FileOperation(
        true,
        items
    )

}

fun checkIfFolderExists(folderName: String): FileOperation<Boolean> {
    try {
        val (exists, timeTaken) = measureTimedValue {
            val folderPath = Path("$OUTPUT_PATH/$folderName")
            folderPath.exists()
        }
        println("SUCCESS: Checked for folder $folderName in $timeTaken")
        return FileOperation(true, exists)

    } catch (e: Exception) {
        return FileOperation(
            success = false, payload = false, errorMessage = "FAILED: $e"
        )
    }
}

fun createOutputFolder(folderName: String, overwriteFolder: Boolean): FileOperation<Unit> {
    try {
        val timeTaken = measureTime {
            Files.createDirectories(Paths.get("$OUTPUT_PATH/$folderName"))
        }
        println("SUCCESS: Created folder $folderName in $timeTaken")
        return FileOperation(true, Unit)

    } catch (e: Exception) {
        if (e is java.nio.file.FileAlreadyExistsException && overwriteFolder) {
            println("SUCCESS: $folderName folder already exists but overwriting folders is enabled")
            return FileOperation(true, Unit)
        }
        return FileOperation(
            success = false, payload = Unit, errorMessage = "FAILED: $e"
        )
    }
}

fun writeItemsToFile(
    folderName: String,
    fileName: String,
    items: List<InventoryItem>,
    overwriteFile: Boolean
): FileOperation<Unit> {
    try {
        val timeTaken = measureTime {
            val file = Path("$OUTPUT_PATH/$folderName/$fileName")
            if (overwriteFile) {
                file.writeLines(
                    items.map { it.toString() },
                    Charset.defaultCharset(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING,
                    StandardOpenOption.WRITE
                )
            } else {
                file.writeLines(items.map { it.toString() }, Charset.defaultCharset(), StandardOpenOption.CREATE_NEW)
            }
        }

        println("SUCCESS: Wrote ${items.size} items to $fileName in $timeTaken")
        return FileOperation(true, Unit)
    } catch (e: Exception) {
        return FileOperation(false, Unit, "FAILED: $e")
    }
}

fun moveFiles(sourceFolderPath: String, targetFolderPath: String, overwriteFile: Boolean): FileOperation<Unit> {
    try {
        val (fileCount, timeTaken) = measureTimedValue {
            val source = Paths.get("$OUTPUT_PATH/$sourceFolderPath")
            val target = Paths.get("$OUTPUT_PATH/$targetFolderPath")
            if (!source.exists() || !source.isDirectory()) {
                println("FAILED: $sourceFolderPath doesn't exist or not a directory")
                return FileOperation(false, Unit, "FAILED: $sourceFolderPath doesn't exist or is not a directory")
            }

            if (!target.exists()) {
                createOutputFolder(targetFolderPath, false)
            }

            var count = 0

            val files = Files.list(source).use { stream ->
                stream.filter { path -> Files.isRegularFile(path) }.toList()
            }

            files.forEach { file ->
                try {
                    val targetFile = target.resolve(file.name)
                    if (overwriteFile) {
                        Files.move(file, targetFile, StandardCopyOption.REPLACE_EXISTING)
                    } else {
                        Files.move(file, targetFile)
                    }
                } catch (e: Exception) {
                    return FileOperation(false, Unit, "FAILED: Could not move ${file.name} with exception $e")
                }
                count++
            }
            count
        }
        println("SUCCESS: Moved $fileCount files from $sourceFolderPath to $targetFolderPath in $timeTaken")
        return FileOperation(true, Unit)


    } catch (e: Exception) {
        return FileOperation(
            success = false, payload = Unit, errorMessage = "FAILED: $e"
        )
    }
}
