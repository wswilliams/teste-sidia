package com.sidia.tracker.core.utils

suspend fun <T> runSafely(block: suspend () -> T): Result<T> {
    return try {
        Result.Success(block())
    } catch (exception: Throwable) {
        Result.Error(exception)
    }
}
