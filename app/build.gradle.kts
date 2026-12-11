plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    // Добавляем плагин для публикации
    `maven-publish`
}

android {
    namespace = "com.example.mysein"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.mysein"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }

    // НОВОЕ: Указываем, что будем публиковать вариант release
    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }
}

// НОВОЕ: Блок настройки публикации
afterEvaluate {
    publishing {
        publications {
            create<MavenPublication>("release") {
                // Для Android-модуля используем компонент "release"
                from(components["release"])

                // Замените на ваш groupId (обычно com.github.ВАШ_ЛОГИН)
                groupId = "com.github.zaitsevsein-eng"
                // Имя артефакта (может быть любым, например, имя вашего проекта)
                artifactId = "kotlin"
                // Версия вашей библиотеки
                version = "1.0.0"
            }
        }
        repositories {
            maven {
                name = "GitHubPackages"
                // URL реестра GitHub Packages: https://maven.pkg.github.com/OWNER/REPOSITORY
                url = uri("https://maven.pkg.github.com/zaitsevsein-eng/kotlin")
                credentials {
                    // Имя пользователя GitHub
                    username = project.findProperty("gpr.user") as String? ?: System.getenv("USERNAME")
                    // Токен, который вы уже создали
                    password = project.findProperty("gpr.key") as String? ?: System.getenv("TOKEN")
                }
            }
        }
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    // Основные зависимости для тестов
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.7.3")
    testImplementation("io.mockk:mockk:1.13.8")
    testImplementation("androidx.arch.core:core-testing:2.2.0")
    // Инструментальные тесты
    androidTestImplementation("androidx.test:runner:1.7.0")
    androidTestImplementation(libs.androidx.rules)
    androidTestImplementation(libs.androidx.junit)


    androidTestImplementation("androidx.test.uiautomator:uiautomator:2.2.0")
    androidTestImplementation("io.mockk:mockk-android:1.14.7")
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)

}