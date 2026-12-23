// AOSP's common library (frameworks/ex/common, the module android-common): sources in work/frameworks-ex/common.
plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "com.android.common"
    compileSdk {
        version = release(37)
    }
    defaultConfig {
        minSdk = 33
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    lint {
        // upstream's code as it is: its lint findings are not this build's to fail on
        abortOnError = false
        checkReleaseBuilds = false
    }
    sourceSets {
        getByName("main") {
            java.setSrcDirs(listOf("../work/frameworks-ex/common/java"))
        }
    }
}
