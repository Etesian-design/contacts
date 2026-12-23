// AOSP's PhoneCommon (packages/apps/PhoneCommon, the module com.android.phone.common-lib): sources in work/phonecommon.
plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "com.android.phone.common"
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
            java.setSrcDirs(listOf("../work/phonecommon/src"))
            res.setSrcDirs(listOf("../work/phonecommon/res"))
        }
    }
}
