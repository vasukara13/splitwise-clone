package org.example.storage

// Jackson's core class responsible for converting
// JSON <-> Kotlin/Java objects
import com.fasterxml.jackson.databind.ObjectMapper

// Jackson module that teaches Jackson how Kotlin works
// (data classes, default values, null-safety, constructors)
import com.fasterxml.jackson.module.kotlin.KotlinModule

// Kotlin extension function that allows calling
// mapper.readValue<T>(...) without passing Class<T>
import com.fasterxml.jackson.module.kotlin.readValue

// Java File class used to represent and work with files on disk
import java.io.File


/**
 * JsonStorage is responsible for:
 * 1. Saving application data as JSON to a file
 * 2. Loading application data from a JSON file
 *
 * This class acts as a simple persistence layer.
 */
class JsonStorage(

    // Path of the JSON file where data is stored.
    // If no path is provided, "data.json" is used by default.
    private val filePath: String = "data.json"

) {

    /**
     * ObjectMapper is Jackson's main engine.
     *
     * We register KotlinModule so Jackson can:
     * - Call Kotlin constructors correctly
     * - Use default parameter values
     * - Respect non-null properties
     * - Work properly with data classes
     */
    private val mapper: ObjectMapper =
        ObjectMapper().registerModule(KotlinModule.Builder().build())


    /**
     * Loads application data from the JSON file.
     *
     * @return AppData
     * - If the file exists: JSON is read and converted to AppData
     * - If the file does not exist: a new AppData() is returned
     */
    fun load(): AppData {

        // Create a File object that points to the JSON file.
        // This does not read the file yet.
        val file = File(filePath)

        return if (file.exists()) {

            // If the file exists:
            // 1. Read JSON from the file
            // 2. Deserialize it into an AppData object
            mapper.readValue(file)

        } else {

            // If the file does not exist:
            // Return a new AppData instance with default values.
            // This prevents crashes on first application run.
            AppData()
        }
    }


    /**
     * Saves application data to the JSON file.
     *
     * @param data The AppData object that should be written to disk
     */
    fun save(data: AppData) {

        // Create a File object pointing to the JSON file.
        val file = File(filePath)

        // Convert the AppData object to JSON and write it to the file.
        //
        // writerWithDefaultPrettyPrinter():
        // - Formats JSON with indentation
        // - Makes it human-readable
        mapper
            .writerWithDefaultPrettyPrinter()
            .writeValue(file, data)
    }
}
