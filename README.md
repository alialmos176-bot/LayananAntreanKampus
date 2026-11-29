# SISTEM LAYANAN ANTREAN KAMPUS

## 1. Deskripsi Proyek

Sistem Layanan Antrean Kampus merupakan aplikasi sederhana yang dirancang untuk membantu proses pengelolaan dan pemanggilan antrean di lingkungan kampus.

Proyek ini menerapkan **Bridge Design Pattern** untuk memisahkan jenis antrean dengan media yang digunakan untuk menyampaikan informasi antrean.

Dengan pola ini, jenis antrean dan media penyampaian dapat dikembangkan secara terpisah tanpa harus mengubah kelas yang sudah ada.

## 2. Tujuan Proyek

- Menerapkan Bridge Design Pattern dalam sistem layanan antrean kampus.
- Memisahkan Abstraction dan Implementor.
- Mendukung berbagai jenis antrean dan media pemanggilan.
- Menerapkan pergantian media secara dinamis.
- Menyediakan mekanisme fallback ketika media utama tidak aktif.
- Mengembangkan implementasi menggunakan Java dan Python.

## 3. Jenis Antrean (Abstraction)

Sistem memiliki beberapa jenis antrean:

1. Antrean Reguler.
2. Antrean Prioritas.
3. Janji Temu Dosen PA.
4. Antrean Konsultasi Akademik.

## 4. Media Pemanggilan (Implementor)

Media yang digunakan untuk menyampaikan informasi antrean:

1. Printer Tiket.
2. Layar Panggil.
3. Suara Panggilan.
4. Notifikasi Aplikasi.
5. Notifikasi WhatsApp.

## 5. Teknologi yang Digunakan

- Java JDK 8.
- Apache Maven.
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
├── src/
│   ├── main/
│   │   └── java/
│   │       └── antrean/
│   └── test/
│       └── java/
│           └── antrean/
└── python/
    ├── media_antrean.py
    ├── antrean.py
    └── main.py
```

## 7. Cara Menjalankan Program Java

Pastikan Java JDK 8 dan Maven sudah terpasang.

Jalankan pengujian:

```powershell
mvn clean test
```

Untuk menjalankan aplikasi utama:

```powershell
mvn compile
java -cp target/classes antrean.Main
```

## 8. Cara Menjalankan Program Python

Pastikan Python sudah terpasang, kemudian jalankan:

```powershell
python python\main.py
```

## 9. Pengujian Sistem

Pengujian dilakukan menggunakan JUnit 5 dengan enam skenario pengujian, yaitu:

1. Pengujian judul antrean reguler.
2. Pengujian isi antrean reguler.
3. Pengujian pergantian media.
4. Pengujian kondisi media tidak aktif.
5. Pengujian pemanggilan antrean.
6. Pengujian fallback otomatis ke media cadangan.

Hasil pengujian terakhir:

- Total pengujian: 6.
- Kegagalan: 0.
- Error: 0.
- Status: BUILD SUCCESS.

## 10. Pengembangan Sistem

Sistem dikembangkan dengan menambahkan satu Concrete Implementor baru, yaitu `MediaWhatsApp`, dan satu Refined Abstraction baru, yaitu `AntreanKonsultasiAkademik`.

Kedua pengembangan tersebut dilakukan melalui commit terpisah tanpa mengubah kelas-kelas lama.

## 11. Design Pattern

Proyek ini menggunakan **Bridge Design Pattern**, yaitu pola desain struktural yang memisahkan abstraksi dari implementasinya sehingga keduanya dapat dikembangkan secara independen.