
# TABEL 7. CHECKLIST EVALUASI BRIDGE DESIGN PATTERN

## Sistem Layanan Antrean Kampus

| No. | Kriteria Evaluasi | Status | Bukti pada Program |
|---|---|---|---|
| 1 | Interface Implementor hanya berisi operasi dasar yang dibutuhkan Abstraction. | Terpenuhi | Interface MediaAntrean memiliki metode aktif(), tampilkan(), dan nama(). |
| 2 | Tidak menggunakan instanceof atau pemeriksaan tipe Implementor di dalam kelas Abstraction. | Terpenuhi | Kelas Antrean menggunakan interface MediaAntrean tanpa memeriksa jenis kelas media. |
| 3 | Implementor diberikan dari luar dan tidak dibuat langsung di konstruktor Abstraction. | Terpenuhi | Objek media diterima melalui konstruktor Antrean dan dapat diganti menggunakan setMedia(). |
| 4 | Implementor dapat diganti ketika program sedang berjalan. | Terpenuhi | Metode setMedia() memungkinkan pergantian media utama saat program berjalan. |
| 5 | Penambahan kelas baru tidak mengharuskan perubahan kelas lama pada commit perluasan. | Terpenuhi | MediaWhatsApp dan AntreanKonsultasiAkademik ditambahkan melalui commit terpisah. |

## Penjelasan Evaluasi

1. Interface MediaAntrean berfungsi sebagai kontrak yang mengatur operasi dasar seluruh media pemanggilan.
2. Kelas Antrean tidak bergantung pada kelas media tertentu karena hanya menggunakan interface MediaAntrean.
3. Media diberikan melalui konstruktor sehingga kelas Antrean tidak membuat objek media secara langsung.
4. Pergantian media dapat dilakukan melalui metode setMedia() tanpa membuat ulang objek antrean.
5. Sistem dapat diperluas dengan menambahkan Concrete Implementor dan Refined Abstraction baru tanpa mengubah kelas lama pada commit perluasan.

## Kesimpulan

Berdasarkan pemeriksaan terhadap lima kriteria, implementasi Sistem Layanan Antrean Kampus telah memenuhi prinsip utama Bridge Design Pattern.

Pemisahan Abstraction dan Implementor membuat sistem lebih fleksibel, mudah diperluas, serta mengurangi ketergantungan antarkelas.
