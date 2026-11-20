# Catatan Minggu 04: Polymorphism

## Yang saya kerjakan
Pada Minggu 4 ini, saya mengimplementasikan `hitungDenda(int hariTerlambat)` pada `Aset` dan melakukan override di `Ruang`, `Laptop`, serta `AlatLab` menggunakan *multiplier* 1x, 2x, dan 4x dari `Varian.aktif().dendaPerHari`, lengkap dengan validasi hari negatif (`IllegalArgumentException`) dan 0 hari (`0`). Saya juga membuat dua overload `cari(String kata)` dan `cari(String kata, JenisAset jenis)` pada `KatalogAset` untuk pencarian *case-insensitive*. Terakhir, saya menjalankan pengujian lewat `Minggu04PolimorfismeTest`.

## Keputusan desain
Saya memilih meng-override `hitungDenda(int)` di tiap subclass alih-alih memakai percabangan `if-else` berbasis `getJenis()` di `Aset` agar *dynamic binding* berjalan sesuai tipe objek aslinya. Pada `KatalogAset`, saya memisahkan dua overload `cari(...)`, menormalisasi teks dengan `.toLowerCase()`, dan mengembalikan list kosong jika input `null` agar aman dijalankan. Karena aturan minggu ini sudah jelas, saya tidak perlu menambahkan asumsi baru ke `docs/asumsi.md`.

## Kendala
Sempat muncul garis kuning di IDE saat menggunakan percabangan `getJenis()` di `Aset`, lalu saya rapikan dengan memindahkannya ke override di masing-masing subclass. Selain itu, muncul garis merah `Varian cannot be resolved` atau `cannot find symbol: variable Varian` di `Aset.java` yang saya atasi dengan mengecek *import* serta menyesuaikan package `Varian` pada proyek.

## Penggunaan AI
- Alat yang dipakai: Gemini
- Bagian yang dibantu AI: 
Penjelasan tugas Minggu 4, draf `hitungDenda(int)` pada `Aset` dan subclass-nya, overload `cari(...)` di `KatalogAset`, serta penjelasan garis kuning dan error `Varian cannot be resolved`.
- Prompt utama: 
1. `tolong jelaskan dari tugas Polymorphism`
2. `jelaskan fungsi setiap kode`
- Yang saya ubah atau tolak dari saran AI, dan alasannya:
Tidak ada saran yang ditolak, saya mengikuti arahan dan saran dari AI lalu menerapkannya sebagai bahan pembelajaran serta menyesuaikannya dengan struktur proyek
- Satu hal yang saya pahami lebih baik sekarang:
Perbedaan *overriding* (*dynamic binding* saat *runtime* lewat subclass) dan *overloading* (nama method sama dengan parameter berbeda dalam satu class, seperti pada `cari(...)`).