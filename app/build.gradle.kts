// The Contacts app itself: LineageOS's packages/apps/Contacts with Etesian's patches, sources in work/contacts.
plugins {
    alias(libs.plugins.android.application)
}

android {
    // The code's package, as upstream's. The app's id is Etesian's own, so it installs beside a phone's own
    // com.android.contacts (the ROM keeps that id: it is the system's Contacts there).
    namespace = "com.android.contacts"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.bompotis.etesian.contacts"
        minSdk = 33
        // as upstream's AndroidManifest.xml
        targetSdk = 36
        // Releases pass the version (-PcontactsVersion=1.2.3): versionCode 10203, so every release upgrades.
        val v = (project.findProperty("contactsVersion") as String?) ?: "0.1.0"
        versionName = v
        versionCode = v.split(".").map { it.toInt() }.let { (a, b, c) -> a * 10000 + b * 100 + c }
    }

    sourceSets {
        getByName("main") {
            manifest.srcFile("../work/contacts/AndroidManifest.xml")
            java.setSrcDirs(listOf("../work/contacts/src", "../work/contacts/src-bind"))
            kotlin.setSrcDirs(listOf("../work/contacts/src"))
            res.setSrcDirs(listOf("../work/contacts/res"))
            assets.setSrcDirs(listOf("../work/contacts/assets"))
        }
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    buildFeatures {
        buildConfig = true
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    testOptions {
        unitTests.isReturnDefaultValues = true
    }
    lint {
        // upstream's code as it is: its lint findings are not this build's to fail on
        abortOnError = false
        checkReleaseBuilds = false
    }
}

dependencies {
    implementation(project(":phonecommon"))
    implementation(project(":android-common"))
    implementation(project(":vcard"))
    implementation(libs.androidx.annotation)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.cardview)
    implementation(libs.androidx.coordinatorlayout)
    implementation(libs.androidx.core)
    implementation(libs.androidx.drawerlayout)
    implementation(libs.androidx.localbroadcastmanager)
    implementation(libs.androidx.palette)
    implementation(libs.androidx.recyclerview)
    implementation(libs.androidx.swiperefreshlayout)
    implementation(libs.androidx.transition)
    implementation(libs.material)
    implementation(libs.guava)
    implementation(libs.libphonenumber)
    implementation(libs.phonenumber.geocoder)
    implementation(libs.etesian.ui.toolbar)
    implementation(libs.etesian.ui.controls)
    implementation(libs.etesian.ui.widgets)
    implementation(libs.etesian.ui.theme)
    implementation(libs.etesian.ui.fastscroll)

    testImplementation(libs.junit)
}
