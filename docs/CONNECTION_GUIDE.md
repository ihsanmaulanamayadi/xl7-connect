# Panduan Konfigurasi Koneksi – XL7 Connect

## Perbedaan Penting: Wi-Fi Hotspot vs Wireless Android Auto
Jangan samakan kedua koneksi ini:
- **Wi-Fi Hotspot**: HP berfungsi sebagai Access Point untuk membagikan koneksi **internet** ke head unit (misalnya untuk aplikasi bawaan head unit Android).
- **Wireless Android Auto**: Menggunakan Bluetooth untuk *pairing/handshake* awal, lalu otomatis berpindah ke saluran **Wi-Fi 5 GHz P2P (Direct)** milik protokol Android Auto resmi.
- **Konflik Radio**: Sebagian besar smartphone tidak dapat menjalankan Personal Hotspot dan Wireless Android Auto secara bersamaan. Matikan Hotspot saat ingin menggunakan Wireless Android Auto.

---

## A. Koneksi Wi-Fi Hotspot (Internet Sharing)
1. Buka **XL7 Connect** → ketuk kartu **Wi-Fi Hotspot** (atau buka **Connection Guide** → **Open Hotspot Settings**).
2. Aktifkan **Personal Hotspot** secara manual di pengaturan Android.
3. Di head unit Suzuki XL7 (varian dengan dukungan Wi-Fi / head unit Android), buka menu **Settings → Wi-Fi**.
4. Pilih SSID hotspot HP kamu dan masukkan password.
5. Kembali ke XL7 Connect dan ketuk **Refresh** untuk melihat status Hotspot aktif (Hijau).

## B. Koneksi Wireless Android Auto
1. Pastikan head unit Suzuki XL7 (atau adaptor Wireless Android Auto yang terpasang) mendukung Wireless Android Auto.
2. Aktifkan **Bluetooth** di HP dan lakukan pairing dengan head unit (biasanya bernama `SUZUKI` / `SMARTPLAY` / `CAR MULTIMEDIA`).
3. Pastikan **Wi-Fi ON** dan **Hotspot OFF**.
4. Pastikan aplikasi resmi **Android Auto** terpasang dan opsi *Wireless Android Auto* aktif di pengaturan Android Auto.
5. Saat sesi berjalan, indikator **Android Auto** di Dashboard akan berubah menjadi **Hijau (Active / Car Mode)**.

## C. Koneksi Kabel USB
1. Gunakan kabel USB data berkualitas baik (hindari kabel *charge-only*).
2. Hubungkan ke port USB data utama di konsol tengah Suzuki XL7.
3. Buka kunci layar HP dan pilih mode **File Transfer / Android Auto** bila diminta.
4. Jika indikator USB menunjukkan **Merah (Charging Only / Unconfigured)**, ganti kabel dengan kabel data resmi atau periksa port USB mobil.

## D. Menyalakan Head Unit Server (Android Auto Developer Mode)
Fitur ini diperlukan bila menggunakan head unit Android aftermarket (misalnya via Headunit Reloaded / mode Wi-Fi). Android tidak mengizinkan aplikasi pihak ketiga menyalakan server internal Android Auto secara otomatis.
1. Ketuk tombol **Android Auto Settings (Head Unit Server)** di Dashboard atau **Connection Guide**. *(Jika terbuka halaman App Info Android Auto, ketuk **Pengaturan tambahan di aplikasi / Additional settings in the app**)*.
2. Scroll ke bawah ke bagian **Version (Versi)** lalu ketuk **10 kali** berturut-turut → pilih **OK**.
3. Ketuk ikon **titik tiga (⋮)** di pojok kanan atas → pilih **Developer settings** → ketuk **Start head unit server**.
