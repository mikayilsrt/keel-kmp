package com.keel.app.shell

import androidx.compose.ui.window.ComposeUIViewController
import platform.UIKit.UIViewController

// PascalCase follows the Compose Multiplatform convention; Swift calls it as MainViewControllerKt.MainViewController().
/** Hosts [App] in UIKit. The SwiftUI side ignores safe areas so that Compose draws edge-to-edge. */
@Suppress("ktlint:standard:function-naming")
fun MainViewController(): UIViewController = ComposeUIViewController { App() }
