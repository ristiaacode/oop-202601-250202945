# Catatan Minggu 05: Abstraction

## Yang saya kerjakan
Minggu ke 5 ini, saya mengubah `Aset.java` menjadi `abstract class` dengan logika `bisaDipinjam()` serta menjadikan `hitungDenda(...)` sebagai method `abstract`. Saya juga mengimplementasikan interface `AturanDenda` ke dalam `DendaFlat.java` dan `DendaProgresif.java` dengan memakai rumus denda dasar ditambah faktor progresif agar memenuhi syarat minimal 0 di hari ke-0, selalu lebih besar atau sama dengan denda flat, tidak turun saat hari bertambah, dan lebih besar dari denda flat pada hari ke-30. Setelah itu, saya menguji hasilnya lewat `Minggu05AbstraksiTest` dan skrip uji proyek hingga lulus.

## Keputusan desain
Saya mengubah `Aset` sebagai kelas abstrak dan memindahkan atau menyusun aturan perhitungan denda ke implementasi `AturanDenda` agar kontrak denda bisa dibedakan dan diganti tanpa mengubah struktur dasar aset. Untuk `DendaProgresif`, saya memakai kombinasi denda dasar dan komponen progresif bertahap agar kurvanya naik secara wajar dan konsisten melampaui denda flat pada hari ke-30. Aturan tugas sudah cukup jelas sehingga tidak perlu menambah asumsi baru ke `asumsi.md`.

## Kendala
Sempat muncul error `class file version 69.0 ... up to 65.0` dan `BUILD FAILURE` karena ada bentrok versi Java (JDK 25 vs runtime/JVM Java 21) serta file hasil kompilasi lama yang tertinggal. Saya mengatasinya dengan menyelaraskan `JAVA_HOME` dan `Path` ke JDK 25, memastikan Maven memakai Java 25, lalu menjalankan `mvn clean test`dan melakukan rangkaian tes lulus uji.

## Penggunaan AI
- Alat yang dipakai: Gemini
- Bagian yang dibantu AI: Penjelasan perbedaan `abstract class` pada `Aset` dan `interface` pada `AturanDenda`, serta penerapan logika `bisaDipinjam()`, `DendaFlat`, dan `DendaProgresif`, penjelasan error `class file version 69.0` vs `65.0`, pengaturan `JAVA_HOME` dan `Path` untuk JDK 25 di Windows, pengecekan `Minggu05AbstraksiTest` dan `uji.ps1`, serta penjelasan fungsi perintah `mvn clean test -pl core -Dtest=Minggu05AbstraksiTest`.
- Prompt utama:
1. tolong jelaskan materi Abstraction dan cara menerapkan `abstract class` `Aset` serta `interface` `AturanDenda`
2. kenapa tesnya gagal dan muncul error `class file version 69.0` vs `65.0`? dan saat menjalankan uji di file `Minggu05AbstraksiTest.java` hasilnya masih error?
3. fungsi perintah `mvn clean test -pl core -Dtest=Minggu05AbstraksiTest` itu apa?
- Yang saya ubah atau tolak dari saran AI, dan alasannya:
Saya menyesuaikan langkah dan path JDK 25 dengan kondisi instalasi serta environment di laptop saya sendiri sambil mengikuti arahan AI untuk membersihkan target build dan menyamakan versi Java.
- Satu hal yang saya pahami lebih baik sekarang:
Perbedaan penggunaan `abstract class` (`Aset`) dan `interface` (`AturanDenda`) untuk memisahkan struktur atau status inti objek dari aturan perilaku yang bisa diganti-ganti.