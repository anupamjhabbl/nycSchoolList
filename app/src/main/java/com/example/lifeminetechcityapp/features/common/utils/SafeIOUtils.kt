package com.example.lifeminetechcityapp.features.common.utils

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Utility object for performing safe I/O operations using Kotlin Coroutines.
 */
object SafeIOUtils {
    /**
     * Executes a suspending block of code within the IO dispatcher and wraps the result in a [Result] object.
     * This helps in handling potential exceptions during I/O operations gracefully.
     *
     * @param T The type of the result expected from the block.
     * @param block The suspend lambda function to be executed.
     * @return A [Result] object containing either the successful result of type [T] or an exception if an error occurred.
     */
    suspend fun <T> safeCall(block: suspend () -> T): Result<T> =
        withContext(Dispatchers.IO) { runCatching { block() } }
}
