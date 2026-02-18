plugins {
    `kotlin-dsl`
}

group = "com.watermelonkode.buildlogic.convention"

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.compose.gradlePlugin)
}

tasks {
    validatePlugins {
        enableStricterValidation = true
        failOnWarning = true
    }
}

gradlePlugin {
    plugins {
        register("kotlinMultiplatform"){
            id = "watermelonkode.kmp"
            implementationClass = "KmpConventionPlugin"
        }
        register("composeMultiplatform"){
            id = "watermelonkode.cmp"
            implementationClass = "CmpConventionPlugin"
        }
    }
}