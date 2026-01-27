// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
}

// Ensure a consistent, modern JavaPoet version is used everywhere
// including in Gradle plugin classpaths (e.g., Hilt).
buildscript {
    dependencies {
        // Put JavaPoet on the buildscript / plugin classpath
        classpath("com.squareup:javapoet:1.13.0")
    }

    configurations.classpath {
        resolutionStrategy {
            force("com.squareup:javapoet:1.13.0")
        }
    }
}

subprojects {
    configurations.all {
        resolutionStrategy {
            force("com.squareup:javapoet:1.13.0")
        }
    }
}