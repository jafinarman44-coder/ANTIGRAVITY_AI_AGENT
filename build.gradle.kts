// LIFEEASY — Copyright (c) 2026 MAHADI HASAN JEWEL
// Unauthorized use, reproduction, or distribution is prohibited.

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.hilt.android) apply false
    alias(libs.plugins.ksp) apply false
}

// Force androidx.core transitive dependencies to versions compatible with compileSdk=36 / AGP 8.9.1.
// cellar-android:0.1.0 and pdfkmp-android:1.3.1 pull androidx.core:core-ktx:1.19.0 which requires
// compileSdk=37 and AGP 9.1.0. We pin core and core-ktx to 1.15.0 which is compileSdk 36 compatible.
subprojects {
    configurations.all {
        resolutionStrategy {
            force("androidx.core:core:1.15.0")
            force("androidx.core:core-ktx:1.15.0")
        }
    }
}

