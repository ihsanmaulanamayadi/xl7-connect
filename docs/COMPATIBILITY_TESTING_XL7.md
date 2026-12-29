# Pengujian Kompatibilitas Head Unit Suzuki XL7

Gunakan checklist berikut untuk memverifikasi kompatibilitas head unit Suzuki XL7 (baik OEM SmartPlay bawaan pabrik maupun Head Unit Aftermarket berbasis Android OS).

## 1. Identifikasi Jenis Head Unit
| Tipe Head Unit | OS | Wireless Android Auto | Wi-Fi Hotspot Internet | Native Split Screen (Maps + YouTube saat parkir) |
| :--- | :--- | :--- | :--- | :--- |
| **OEM Suzuki XL7 (SmartPlay / 8" Factory)** | Proprietary (Non-Android) | Tergantung varian/tahun atau via dongle wireless AA | Umumnya tidak mendukung | Tidak (hanya Android Auto Coolwalk untuk Maps + Audio) |
| **Aftermarket Android OS Head Unit** | Android 10+ | Ya (via ZLink/CarLink/AA bawaan) | Ya | Ya (hanya saat kendaraan parkir) |

## 2. Skenario Pengujian Aktual
1. **Uji Bluetooth**
   - Matikan Bluetooth → Dashboard harus menampilkan **Abu-abu (Off)**.
   - Nyalakan Bluetooth & pair ke head unit → Dashboard menampilkan **Kuning (Ready/Paired)** saat belum tersambung, dan **Hijau (Connected)** saat profil audio/HFP aktif.
2. **Uji Wi-Fi & Hotspot**
   - Nyalakan Wi-Fi tanpa jaringan → **Kuning (Enabled)**.
   - Hubungkan ke Wi-Fi → **Hijau (Connected)**.
   - Nyalakan Hotspot → **Hijau (Active)** dan jika metode default Wireless Android Auto, banner peringatan konflik harus muncul.
3. **Uji USB**
   - Lepas kabel → **Abu-abu (Disconnected)**.
   - Colok kabel *charging-only* → **Merah (Charging Only / Unconfigured)**.
   - Colok kabel data ke head unit → **Hijau (USB Data / Accessory Connected)**.
4. **Uji Android Auto**
   - Saat Android Auto aktif di head unit → **Hijau (Active / Car Mode)**.
5. **Uji Multi-Window (Perangkat Android OS, kondisi parkir)**
   - Aktifkan Split Screen dari Recent Apps → buka **Split Screen Guide**, status harus menampilkan **Active**, konfirmasi checkbox parkir, lalu uji tombol **Open Maps** dan **Open YouTube**.
