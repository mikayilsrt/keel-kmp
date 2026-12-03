import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    `kotlin-dsl`
    alias(libs.plugins.ktlint)
}

// The convention plugins are linted too. `keel.lint` is defined here and cannot be applied here, so ktlint is applied directly.
ktlint {
    version.set("1.5.0")
    ignoreFailures.set(false)
}

group = "com.keel.app.buildlogic"

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_17
    }
}

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.compose.gradlePlugin)
    compileOnly(libs.composeCompiler.gradlePlugin)
    compileOnly(libs.ksp.gradlePlugin)
    compileOnly(libs.room.gradlePlugin)
    compileOnly(libs.detekt.gradlePlugin)
    compileOnly(libs.ktlint.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("kmpLibrary") {
            id = "keel.kmp.library"
            implementationClass = "KmpLibraryConventionPlugin"
        }
        register("composeMultiplatform") {
            id = "keel.compose.multiplatform"
            implementationClass = "ComposeMultiplatformConventionPlugin"
        }
        register("koin") {
            id = "keel.koin"
            implementationClass = "KoinConventionPlugin"
        }
        register("featureApi") {
            id = "keel.feature.api"
            implementationClass = "FeatureApiConventionPlugin"
        }
        register("featureImpl") {
            id = "keel.feature.impl"
            implementationClass = "FeatureImplConventionPlugin"
        }
        register("room") {
            id = "keel.room"
            implementationClass = "RoomConventionPlugin"
        }
        register("androidApplication") {
            id = "keel.android.application"
            implementationClass = "AndroidApplicationConventionPlugin"
        }
        register("lint") {
            id = "keel.lint"
            implementationClass = "LintConventionPlugin"
        }
    }
}

tasks {
    validatePlugins {
        enableStricterValidation = true
        failOnWarning = true
    }
}
