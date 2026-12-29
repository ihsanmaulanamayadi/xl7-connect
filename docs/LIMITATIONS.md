# Dokumentasi Batasan Fitur (Technical Limitations)

XL7 Connect dibangun 100% menggunakan Android API resmi tanpa root, tanpa modifikasi sistem, dan tanpa simulasi palsu.

1. **Aktivasi Wi-Fi Hotspot Otomatis (Android 10+)**
   - Android membatasi izin `TETHER_PRIVILEGED` khusus untuk aplikasi sistem. Aplikasi pihak ketiga tidak diizinkan menyalakan Personal Hotspot (internet tethering) secara diam-diam.
   - Solusi resmi di aplikasi: deteksi status hotspot aktual + tombol pintas 1-tap langsung ke menu Hotspot & Tethering Android.

2. **Protokol Wireless Android Auto**
   - Handshake Wireless Android Auto (Bluetooth → Wi-Fi 5 GHz P2P) dan proyeksi layar dikelola sepenuhnya oleh aplikasi resmi Google Android Auto (`com.google.android.projection.gearhead`).
   - Aplikasi pendamping hanya memverifikasi prasyarat, menampilkan status Car Mode aktual, dan mengarahkan pengguna ke pengaturan resmi.

3. **Pemutaran Video YouTube di Android Auto**
   - Google secara resmi memblokir pemutaran video YouTube pada Android Auto saat berkendara demi keselamatan pengemudi.
   - XL7 Connect tidak melakukan *bypass* atau modifikasi terhadap pembatasan keselamatan ini.

4. **Kontrol Split Screen pada Head Unit OEM Suzuki XL7**
   - Head unit bawaan pabrik (OEM) tidak menyediakan API bagi aplikasi Android di smartphone untuk mengatur layout split-screen di layar head unit.
   - Fitur peluncuran berdampingan (*adjacent launch*) hanya berlaku pada perangkat/head unit berbasis Android OS yang mendukung native Multi-Window, dan wajib digunakan hanya saat kendaraan parkir.
