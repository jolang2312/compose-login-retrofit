# Compose Login + Retrofit

Aplikasi autentikasi Android berbasis Jetpack Compose & Kotlin yang terhubung ke layanan backend REST API menggunakan Retrofit dan Gson converter.

## Fitur Utama
- **Antarmuka Login Compose:** Form input kredensial modern menggunakan Material 3.
- **Integrasi Retrofit & Gson:** Serialisasi LoginRequest dan LoginResponse ke endpoint API.
- **Tema Terstruktur:** Menggunakan paket ui.theme (Color, Theme, Type).

## Tech Stack
- **Bahasa & Framework:** Kotlin, Jetpack Compose (Material 3)
- **Database / Backend:** REST API (Retrofit 2, Gson Converter)
- **Autentikasi & Tools:** AndroidX Compose, ApiClient & ApiService

## Struktur Projek
```text
login/
├── app/src/main/java/com/example/login/
│   ├── MainActivity.kt
│   ├── ApiClient.kt / ApiService.kt
│   ├── LoginRequest.kt / LoginResponse.kt
│   └── ui/theme/
└── build.gradle.kts
```

## Cara Menjalankan / Build
1. Buka folder projek menggunakan **Android Studio**.
2. Tunggu hingga proses **Gradle Sync** selesai mengunduh seluruh dependensi.
3. Pilih emulator Android atau perangkat fisik (USB Debugging aktif), lalu klik **Run (`Shift + F10`)** atau jalankan:
   ```bash
   ./gradlew assembleDebug
   ```
