plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.kapt)
    jacoco
}

android {
    namespace = "com.rikezero.pedeai"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.rikezero.pedeai"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.14"
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.koin.android)
    implementation(libs.koin.androidx.compose)
    implementation(libs.androidx.datastore.preferences)

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.core)
    implementation(libs.androidx.compose.material.icons.extended)

    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    kapt(libs.androidx.room.compiler)

    implementation(libs.kotlinx.coroutines.android)

    testImplementation(libs.junit)
    testImplementation(libs.kotlinx.coroutines.test)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}

jacoco {
    toolVersion = "0.8.12"
}

// Classes whose logic cannot be exercised by local unit tests: Android entry points,
// generated code, DI wiring and Compose UI (covered by instrumented tests instead).
private val coverageExclusions = listOf(
    // Android framework entry points
    "**/MainActivity*",
    "**/PedeAiApplication*",
    // build-time generated code
    "**/R.class",
    "**/R$*.class",
    "**/BuildConfig.*",
    "**/Manifest*.*",
    "**/*_Impl*",
    "**/ComposableSingletons*",
    // Koin module declarations — pure wiring, no branching logic
    "**/di/**",
    // Compose UI layer (screens, navigation, shared composables, theme definitions)
    "**/*ScreenKt*",
    "**/*TestTags*",
    "**/PedeAiNavHostKt*",
    "**/PedeAiTopBarKt*",
    "**/EmptyStateKt*",
    "**/OrderCardStackKt*",
    "**/theme/ColorKt*",
    "**/theme/ThemeKt*",
    "**/theme/TypeKt*",
    "**/theme/ShapeKt*",
    // Room declarations: entities, database and DAO contracts hold no hand-written logic
    "**/data/local/entity/**",
    "**/data/local/database/**",
    "**/data/local/dao/**",
    // DataStore-backed preferences need a real Context — covered by instrumented tests
    "**/ThemePreferences*",
    "**/theme/ThemeViewModel*"
)

private fun Project.coveredClasses() = fileTree(layout.buildDirectory.dir("tmp/kotlin-classes/debug")) {
    exclude(coverageExclusions)
}

private fun Project.unitTestExecutionData() = fileTree(layout.buildDirectory) {
    include("jacoco/testDebugUnitTest.exec")
}

tasks.register<JacocoReport>("jacocoTestReport") {
    dependsOn("testDebugUnitTest")
    group = "verification"
    description = "Generates a coverage report for local unit tests on the debug variant."

    reports {
        html.required.set(true)
        xml.required.set(true)
    }

    classDirectories.setFrom(coveredClasses())
    sourceDirectories.setFrom(files("src/main/java"))
    executionData.setFrom(unitTestExecutionData())
}

// Coverage floor. Current numbers sit well above these thresholds (see README);
// the gap is deliberate headroom so refactors don't fail the build over noise,
// while a real drop in tested logic still does.
tasks.register<JacocoCoverageVerification>("jacocoCoverageVerification") {
    dependsOn("jacocoTestReport")
    group = "verification"
    description = "Fails the build when unit test coverage drops below the agreed minimum."

    classDirectories.setFrom(coveredClasses())
    sourceDirectories.setFrom(files("src/main/java"))
    executionData.setFrom(unitTestExecutionData())

    violationRules {
        rule {
            element = "BUNDLE"
            limit {
                counter = "LINE"
                value = "COVEREDRATIO"
                minimum = "0.80".toBigDecimal()
            }
            limit {
                counter = "BRANCH"
                value = "COVEREDRATIO"
                minimum = "0.80".toBigDecimal()
            }
        }
    }
}

tasks.named("check") {
    dependsOn("jacocoCoverageVerification")
}
