# PREMIUM HUB — Android project

Aplikasi Android native berbasis Kotlin dan Jetpack Compose.

## Membuka proyek
1. Ekstrak ZIP ini.
2. Buka folder `PremiumHubAndroid` melalui Android Studio.
3. Pastikan Android SDK API 35 tersedia.
4. Tunggu Gradle Sync selesai.
5. Pilih **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
6. APK debug akan tersedia di `app/build/outputs/apk/debug/app-debug.apk`.

## Catatan implementasi
- Tampilan katalog dan dashboard admin sudah dibuat sebagai prototipe lokal.
- Tombol ADMIN/PELANGGAN hanya mengganti tampilan demo; belum merupakan autentikasi sungguhan.
- Data produk masih tersimpan sementara di memori aplikasi.
- Checkout mencatat item ke keranjang demo, belum memproses pembayaran.
- Harga contoh bukan penawaran resmi. Aktifkan produk hanya setelah ada jalur distribusi/reseller resmi.
- Untuk rilis produksi, tambahkan backend, autentikasi role-based, database, payment gateway, dan integrasi aktivasi resmi.
