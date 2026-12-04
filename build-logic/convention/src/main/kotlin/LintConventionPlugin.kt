import dev.detekt.gradle.Detekt
import dev.detekt.gradle.extensions.DetektExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.withType
import org.jlleitschuh.gradle.ktlint.KtlintExtension

/** Static analysis: detekt (shared config in `config/detekt/detekt.yml`) and ktlint (rules in `.editorconfig`). */
class LintConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("dev.detekt")
        pluginManager.apply("org.jlleitschuh.gradle.ktlint")

        extensions.configure<DetektExtension> {
            buildUponDefaultConfig.set(true)
            parallel.set(true)
            config.setFrom(rootProject.files("config/detekt/detekt.yml"))
            baseline.set(file("detekt-baseline.xml"))
        }

        tasks.withType<Detekt>().configureEach {
            reports.sarif.required.set(true)
            // Since detekt 2.0.0-alpha.7 the type-resolved tasks pick up generated source dirs registered on the
            // compilation (Compose Resources accessors, KSP output...). Generated code is not ours to lint.
            exclude { it.file.path.contains("${java.io.File.separator}build${java.io.File.separator}") }
        }

        extensions.configure<KtlintExtension> {
            version.set("1.5.0")
            android.set(true)
            ignoreFailures.set(false)
            filter {
                exclude { it.file.path.contains("${java.io.File.separator}build${java.io.File.separator}") }
            }
        }

        // Single entry point for CI and local runs: `./gradlew staticAnalysis` runs ktlint and the detekt tasks
        // relevant to each module, without a hard-coded module list.
        val staticAnalysis = tasks.register("staticAnalysis") {
            group = "verification"
            description = "Runs ktlint and detekt (with type resolution where available) on this module."
            dependsOn("ktlintCheck")
        }
        plugins.withId("com.android.kotlin.multiplatform.library") {
            // Type resolution on the Android compilations (common + android sources). Kotlin/Native sources
            // cannot be type-resolved by detekt, so iosMain gets a plain source set analysis.
            staticAnalysis.configure {
                dependsOn("detektMainAndroid", "detektHostTestAndroid", "detektIosMainSourceSet")
            }
        }
        plugins.withId("com.android.application") {
            staticAnalysis.configure { dependsOn("detektDebug") }
        }
    }
}
