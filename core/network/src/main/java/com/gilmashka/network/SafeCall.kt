package com.gilmashka.network

import kotlinx.coroutines.CancellationException

suspend inline fun <T> safeCall(crossinline line: suspend () -> T): Result<T> {
    return try {
        Result.success(line())
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }
}