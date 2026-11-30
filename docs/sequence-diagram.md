
# UML Sequence Diagram – Sistem Layanan Antrean Kampus

Diagram ini menggambarkan proses pemanggilan antrean ketika media utama tidak aktif sehingga sistem menggunakan media cadangan.

```mermaid
sequenceDiagram
    actor Pengguna
    participant Main
    participant Antrean as AntreanReguler
    participant MediaUtama as MediaTidakAktif
    participant MediaCadangan as NotifikasiAplikasi

    Pengguna->>Main: Menjalankan program
    Main->>Antrean: Membuat AntreanReguler
    Main->>Antrean: setMediaCadangan(NotifikasiAplikasi)
    Main->>Antrean: panggil()

    Antrean->>Antrean: susunJudul()
    Antrean->>Antrean: susunIsi()

    Antrean->>MediaUtama: aktif()
    MediaUtama-->>Antrean: false

    Antrean->>Antrean: Menampilkan pesan media utama gagal
    Antrean->>Antrean: Memeriksa media cadangan
    Antrean->>MediaCadangan: aktif()
    MediaCadangan-->>Antrean: true

    Antrean->>MediaCadangan: nama()
    MediaCadangan-->>Antrean: Notifikasi Aplikasi

    Antrean->>MediaCadangan: tampilkan(judul, isi)
    MediaCadangan-->>Antrean: Informasi antrean ditampilkan

    Antrean->>Antrean: setMedia(MediaCadangan)
    Antrean-->>Main: Proses pemanggilan selesai
    Main-->>Pengguna: Informasi antrean berhasil disampaikan
```
</mermaid>
