# Dokumentasi Optimasi Performa & Ukuran APK

Target utama XL7 Connect adalah startup instan, konsumsi RAM/baterai minimal, dan ukuran APK sekecil mungkin.

## 1. Optimasi Ukuran APK
- **Minimal Dependencies**: Hanya menggunakan `core-ktx`, `lifecycle`, `activity-compose`, dan `material3` (tanpa `material-icons-extended`, tanpa Room/SQLite, tanpa library networking/image loader, tanpa SDK iklan).
- **R8 Full Mode & Resource Shrinking**: `isMinifyEnabled = true`, `isShrinkResources = true`, dan `android.enableR8.fullMode=true`.
- **Resource Configuration Filtering**: Hanya menyertakan resource bahasa `en` dan `in`.
- **Vector-Only Assets**: Ikon launcher menggunakan XML vector ringan (< 2 KB), tanpa aset bitmap/PNG besar.
- **Packaging Excludes**: Membuang file metadata Kotlin/lisensi yang tidak diperlukan di runtime.

## 2. Optimasi RAM, CPU & Baterai
- **Zero Background Services**: Tidak ada `Service`, `ForegroundService`, atau `WorkManager` yang berjalan terus-menerus.
- **Lifecycle-Aware BroadcastReceiver**: Listener status Bluetooth/Wi-Fi/USB/Hotspot hanya didaftarkan di `onStart()` dan langsung dilepas di `onStop()`.
- **No Heavy Animations**: UI datar bertema hitam-merah minimalis untuk efisiensi GPU dan keterbacaan di dalam kabin mobil.
- **Zero Database Overhead**: Preferensi ringan disimpan di `SharedPreferences`.
