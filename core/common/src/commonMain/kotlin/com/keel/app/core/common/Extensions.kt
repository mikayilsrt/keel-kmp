package com.keel.app.core.common

import kotlin.coroutines.cancellation.CancellationException

// Catching every Throwable is the point of a runCatching variant: failures are returned as a Result.
/** Like [runCatching] but rethrows [CancellationException] so structured concurrency keeps working. */
@Suppress("TooGenericExceptionCaught")
suspend inline fun <T> suspendRunCatching(crossinline block: suspend () -> T): kotlin.Result<T> =
    try {
        kotlin.Result.success(block())
    } catch (e: CancellationException) {
        throw e
    } catch (e: Throwable) {
        kotlin.Result.failure(e)
    }
