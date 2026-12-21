import com.android.build.api.dsl.VariantDimension

plugins {
    alias(libs.plugins.aboutLibraries)
    alias(libs.plugins.aboutLibrariesAndroid)
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.sortDependencies)
    alias(libs.plugins.dependencyAnalysis)
    alias(libs.plugins.ktlint)
    id("org.jetbrains.dokka")
    alias(libs.plugins.detekt)
    alias(libs.plugins.kotlin.parcelize)
    kotlin("plugin.power-assert") version libs.versions.kotlin.get()
    id("com.jraska.module.graph.assertion") version "2.9.1"
}

/**
 * Type safety for buildConfigField
 */
private inline fun <reified ValueT> VariantDimension.buildConfigField(
    name: String,
    value: ValueT,
) {
    val resolvedValue: String =
        when (value) {
            is String -> "\"$value\""
            is Boolean -> "Boolean.parseBoolean(\"$value\")"
            else -> value.toString()
        }

    buildConfigField(ValueT::class.java.simpleName, name, resolvedValue)
}

android {
    namespace = "com.brokenkernel.didacticdisco"

    defaultConfig {
        applicationId = "com.brokenkernel.didacticdisco"
        versionCode = 1
        versionName = "0.0.$versionCode"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
            buildConfigField("ENABLE_STRICT_MODE_DEATH", true)
        }
        debug {
            buildConfigField("ENABLE_STRICT_MODE_DEATH", false)
        }
    }
    flavorDimensions += "appStore"
    productFlavors {
        create("googleplay") {
            dimension = "appStore"
            applicationIdSuffix = ".googleplay"
            versionNameSuffix = "-googleplay"
            isDefault = true
        }
        create("fdroid") {
            dimension = "appStore"
            applicationIdSuffix = ".fdroid"
            versionNameSuffix = "-fdroid"
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
    dependenciesInfo {
        includeInApk = true
        includeInBundle = true
    }
    lint {
        lintConfig = rootProject.file("config/lint.xml")
        baseline = file("lint-baseline.xml")
        checkDependencies = true
        warningsAsErrors = true
    }
    packaging {
        jniLibs {
            // unable to strip, so shut up warnings
            keepDebugSymbols.add("**/libandroidx.graphics.path.so")
            keepDebugSymbols.add("**/libdatastore_shared_counter.so")
            keepDebugSymbols.add("**/libgraphics-core.so")
            keepDebugSymbols.add("**/libink.so")
        }
    }
    androidResources {
//        generateLocaleConfig = true
    }
}

dependencies {
    implementation(enforcedPlatform(libs.androidx.compose.bom))
    implementation(enforcedPlatform(libs.kotlin.bom))
    implementation(projects.components)
    implementation(projects.coreinfra)
    implementation(projects.features.debug.api)
    implementation(projects.features.debug.impl)
    implementation(projects.features.homescreen.api)
    implementation(projects.features.homescreen.impl)
    implementation(projects.features.recorder.api)
    implementation(projects.features.recorder.impl)
    implementation(projects.features.spectrogram.api)
    implementation(projects.features.spectrogram.impl)
    implementation(libs.aboutlibraries.compose.m3)
    implementation(libs.aboutlibraries.core)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.animation)
    implementation(libs.androidx.annotation)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material3.adaptive.navigation.suite)
    implementation(libs.androidx.compose.runtime)
    implementation(libs.androidx.compose.runtime.android)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.text)
    implementation(libs.androidx.foundation)
    implementation(libs.androidx.foundation.layout)
    implementation(libs.androidx.lifecycle.viewmodel)
    implementation(libs.androidx.lifecycle.viewmodel.navigation3)
    implementation(libs.androidx.navigation3.runtime)
    implementation(libs.androidx.navigation3.ui)
    implementation(libs.androidx.runtime.saveable)
    implementation(libs.kotlin.parcelize.runtime)
    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.mikepenz.aboutlibraries.compose.core)

    debugImplementation(libs.androidx.compose.ui.tooling)

    debugRuntimeOnly(libs.androidx.compose.ui.test.manifest)
    debugRuntimeOnly(libs.leakcanary.android)

    releaseRuntimeOnly(libs.leakcanary.android.release)
    releaseRuntimeOnly(libs.leakcanary.object1.watcher.android)

    testImplementation(libs.androidx.compose.ui.unit)
    testImplementation(libs.junit)

    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.monitor)
    androidTestImplementation(libs.junit)

    androidTestRuntimeOnly(libs.androidx.runner)
    androidTestRuntimeOnly(libs.kotlinx.coroutines.test)
    androidTestRuntimeOnly(libs.leakcanary.android.instrumentation)

    detektPlugins(libs.bundles.detektLintPlugins)

    ktlintRuleset(libs.ktlintCompose)

    lintChecks(libs.bundles.androidLintChecks)
}

composeCompiler {
    includeSourceInformation = true
    includeTraceMarkers = true
    featureFlags = setOf()
}

kotlin {
    compilerOptions {
        allWarningsAsErrors = true
        extraWarnings = true
    }
    explicitApi()
}

ktlint {
    version.set("2.0.0")
}

moduleGraphAssert {
    assertOnAnyBuild = true
    allowed =
        arrayOf(
            ":.* -> :coreinfra",
            ":.* -> :components",
            ":.* -> :features:.*:api",
            ":app -> :features:.*:impl",
        )
}
