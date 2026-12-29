# XL7 Connect – Smart Head Unit Companion

Aplikasi Android ringan berbahasa Kotlin (Jetpack Compose, Material Design 3, MVVM) sebagai pendamping head unit **Suzuki XL7** dengan fokus pada konektivitas aktual (tanpa simulasi), performa ringan, dan ukuran APK minimal.

## Fitur Utama
- **Dashboard Status Aktual**: Menampilkan status nyata Bluetooth, Wi-Fi, Wi-Fi Hotspot, Android Auto (Car Mode), dan USB Connection menggunakan Android API native dengan indikator warna (Hijau = Connected, Kuning = Waiting, Abu-abu = Disconnected, Merah = Error).
- **Multi-Metode Koneksi**: Panduan dan pintasan resmi untuk Wi-Fi Hotspot (internet sharing), Wireless Android Auto, dan USB Connection.
- **Split Screen & Multimedia (Mode Parkir)**: Pemeriksaan dukungan Multi-Window Android serta panduan resmi keselamatan (Google Maps + YouTube hanya pada layar/head unit yang mendukung saat kendaraan parkir).
- **Super Ringan**: Tanpa database, tanpa iklan, tanpa animasi berat, tanpa background service permanen, dan ukuran APK dioptimasi dengan R8 + resource shrinking.

## Cara Mendapatkan File `.apk` (Siap Install)

### Opsi 1: Otomatis via GitHub Actions (Tanpa Install Android Studio)
1. Push repository ini ke GitHub.
2. Buka tab **Actions** di repository GitHub kamu.
3. Pilih workflow **Build XL7 Connect APK** yang selesai (centang hijau).
4. Scroll ke bawah ke bagian **Artifacts** lalu download **`XL7Connect-Release-APK`**.
5. Ekstrak file `.zip`, pindahkan `.apk` ke HP Android 10+, dan install.

### Opsi 2: Build Lokal di Android Studio
1. Buka folder `XL7Connect` di Android Studio (Koala / Ladybug atau lebih baru, JDK 17).
2. Tunggu Gradle Sync selesai.
3. Pilih menu **Build → Build Bundle(s) / APK(s) → Build APK(s)**.

## Struktur Modul
- `MainActivity` — Entry point Compose & lifecycle-aware broadcast receiver (foreground only)
- `DashboardScreen` — Dashboard utama indikator status & tombol aksi besar
- `ConnectionManager` — Koordinator seluruh modul koneksi
- `BluetoothManager` — Deteksi status Bluetooth, pairing & profil audio/car
- `WiFiManager` — Deteksi status Wi-Fi & transport jaringan
- `HotspotManager` — Deteksi interface AP/tethering & pintasan pengaturan Hotspot
- `USBManager` — Deteksi USB accessory, host device, dan status data vs charging-only
- `AndroidAutoManager` — Deteksi instalasi Android Auto & status Car Mode resmi
- `SplitScreenGuide` — Panduan multi-window & keselamatan multimedia saat parkir
- `SettingsScreen` — Pengaturan metode koneksi default & filter nama head unit

## Dokumentasi Lengkap
- [Panduan Konfigurasi Koneksi](docs/CONNECTION_GUIDE.md)
- [Pengujian Kompatibilitas Head Unit Suzuki XL7](docs/COMPATIBILITY_TESTING_XL7.md)
- [Dokumentasi Batasan Fitur](docs/LIMITATIONS.md)
- [Dokumentasi Optimasi Performa & APK](docs/PERFORMANCE_OPTIMIZATION.md)
