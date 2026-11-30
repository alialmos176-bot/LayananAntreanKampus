# SISTEM LAYANAN ANTREAN KAMPUS

## 1. Deskripsi Proyek

Sistem Layanan Antrean Kampus merupakan aplikasi sederhana yang dirancang untuk membantu proses pengelolaan dan pemanggilan antrean di lingkungan kampus.

Proyek ini menerapkan **Bridge Design Pattern** untuk memisahkan jenis antrean (Abstraction) dengan media penyampaian informasi (Implementor).

Dengan pola ini, jenis antrean dan media penyampaian dapat dikembangkan secara terpisah tanpa harus mengubah kelas yang sudah ada.

## 2. Tujuan Proyek

- Menerapkan Bridge Design Pattern.
- Memisahkan Abstraction dan Implementor.
- Mendukung berbagai jenis antrean dan media pemanggilan.
- Menerapkan pergantian media secara dinamis.
- Menyediakan mekanisme fallback ketika media utama tidak aktif atau mengalami kegagalan.
- Mengembangkan implementasi menggunakan Java dan Python.

## 3. Jenis Antrean (Abstraction)

Sistem memiliki empat jenis antrean:

1. Antrean Reguler.
2. Antrean Prioritas.
3. Janji Temu Dosen.
4. Antrean Konsultasi Akademik.

## 4. Media Pemanggilan (Implementor)

Sistem menyediakan lima media penyampaian informasi:

1. Printer Tiket.
2. Layar Panggil.
3. Suara Panggilan.
4. Notifikasi Aplikasi.
5. Notifikasi WhatsApp.

Selain itu, terdapat `MediaTidakAktif` untuk membantu pengujian mekanisme fallback.

## 5. Teknologi yang Digunakan

- Java JDK 21.
- Apache Maven 3.10.1.
- JUnit 5.
- Python 3.
- Visual Studio Code.
- Git dan GitHub.

## 6. Struktur Proyek

```text
LayananAntreanKampus/
├── config.properties
├── pom.xml
├── README.md
├── python/
│   ├── antrean.py
│   ├── main.py
│   └── media_antrean.py
└── src/
    ├── main/
    │   └── java/
    │       └── antrean/
    │           ├── Antrean.java
    │           ├── AntreanReguler.java
    │           ├── AntreanPrioritas.java
    │           ├── JanjiTemuDosen.java
    │           ├── AntreanKonsultasiAkademik.java
    │           ├── MediaAntrean.java
    │           ├── PrinterTiket.java
    │           ├── LayarPanggil.java
    │           ├── SuaraPanggilan.java
    │           ├── NotifikasiAplikasi.java
    │           ├── MediaWhatsApp.java
    │           ├── MediaTidakAktif.java
    │           ├── MediaFactory.java
    │           └── Main.java
    └── test/
        └── java/
            └── antrean/
                └── AntreanTest.java
```

## 7. Cara Menjalankan Program Java

Pastikan Java JDK 21 dan Apache Maven sudah terpasang.

Periksa versi Java:

```powershell
java -version
javac -version
mvn -version
```

Jalankan pengujian:

```powershell
mvn clean test
```

Jalankan aplikasi utama:

```powershell
java -cp target/classes antrean.Main
```

Pemilihan media utama dilakukan melalui file `config.properties`.

Contoh konfigurasi:

```properties
media=layar
```

Pilihan media yang tersedia antara lain `printer`, `layar`, `suara`, `notifikasi`, dan `whatsapp`.

## 8. Cara Menjalankan Program Python

Pastikan Python sudah terpasang, kemudian jalankan dari folder utama proyek:

```powershell
python python\main.py
```

Implementasi Python menggunakan `ABC` dan `abstractmethod` untuk membentuk interface media antrean.

## 9. Pengujian Sistem

Pengujian Java dilakukan menggunakan JUnit 5 dengan tujuh skenario:

1. Pengujian judul antrean reguler.
2. Pengujian isi antrean reguler.
3. Pengujian pergantian media.
4. Pengujian kondisi media tidak aktif.
5. Pengujian pemanggilan antrean.
6. Pengujian fallback otomatis ketika media utama tidak aktif.
7. Pengujian fallback ketika media utama mengalami exception.

Hasil pengujian terakhir:

- Total pengujian: 7.
- Kegagalan: 0.
- Error: 0.
- Dilewati: 0.
- Status: BUILD SUCCESS.

## 10. Pengembangan Sistem

Pengembangan dilakukan dengan menambahkan:

- `MediaWhatsApp` sebagai Concrete Implementor baru.
- `AntreanKonsultasiAkademik` sebagai Refined Abstraction baru.

Kedua kelas tersebut dibuat melalui dua commit terpisah. Penambahan kelas dilakukan tanpa mengubah kelas-kelas lama pada commit perluasan tersebut.

## 11. Penerapan Bridge Design Pattern

Bridge Design Pattern diterapkan dengan memisahkan dua bagian utama:

- **Abstraction:** mengatur jenis dan perilaku antrean.
- **Implementor:** mengatur media yang digunakan untuk menyampaikan informasi antrean.

Kelas `Antrean` memiliki referensi ke interface `MediaAntrean`. Dengan demikian, media dapat diganti saat program berjalan tanpa mengubah kelas antrean.

Sistem juga menyediakan mekanisme fallback untuk menggunakan media cadangan ketika media utama tidak aktif atau mengalami kegagalan.

## 12. Pembagian Tugas Kelompok

Proyek Sistem Layanan Antrean Kampus dikerjakan oleh tiga anggota kelompok dengan pembagian tanggung jawab sebagai berikut:

| No. | Nama Anggota | Tanggung Jawab |
|---|---|---|
| 1 | Hirza | Ketua kelompok, analisis kebutuhan sistem, perancangan Bridge Pattern, UML, dan koordinasi proyek. |
| 2 | Alma | Pengembangan Abstraction, implementasi program Java dan Python, serta integrasi sistem. |
| 3 | Reihan | Pengembangan Concrete Implementor dan Factory, pengujian JUnit 5, dokumentasi, dan penyusunan laporan. |

Seluruh anggota kelompok bekerja sama dalam proses pemeriksaan program, penyusunan laporan akhir, pembuatan video demonstrasi, serta persiapan presentasi.

Setiap anggota bertanggung jawab memahami konsep Bridge Design Pattern dan hasil implementasi sistem secara keseluruhan.

## 13. Repository

Kode sumber proyek tersedia di GitHub:

https://github.com/alialmos176-bot/LayananAntreanKampus

---

**Catatan:** Diagram UML, sequence diagram, laporan teknis, dan dokumentasi demonstrasi akan dilengkapi sebagai bagian dari penyerahan akhir proyek.