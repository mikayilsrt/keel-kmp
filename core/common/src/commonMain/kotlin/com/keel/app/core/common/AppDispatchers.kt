// `kotlinx.coroutines.IO` is required on Kotlin/Native (Dispatchers.IO is an extension there) but resolves to
// the JVM member during detekt's Android type resolution, hence a false-positive UnusedImport.
@file:Suppress("UnusedImport")

package com.keel.app.core.common

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO

/** Injectable dispatchers, so that tests can replace them with a test dispatcher. */
interface AppDispatchers {
    val io: CoroutineDispatcher
    val default: CoroutineDispatcher
    val main: CoroutineDispatcher
}

object DefaultAppDispatchers : AppDispatchers {
    override val io: CoroutineDispatcher = Dispatchers.IO
    override val default: CoroutineDispatcher = Dispatchers.Default
    override val main: CoroutineDispatcher = Dispatchers.Main
}
