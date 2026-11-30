
# UML Class Diagram – Sistem Layanan Antrean Kampus

```mermaid
classDiagram
    class Antrean {
        <<abstract>>
        #MediaAntrean media
        #MediaAntrean mediaCadangan
        +Antrean(MediaAntrean media)
        +setMedia(MediaAntrean media) void
        +setMediaCadangan(MediaAntrean cadangan) void
        +panggil() void
        +susunJudul()* String
        +susunIsi()* String
    }

    class AntreanReguler {
        -String nomorAntrean
        +susunJudul() String
        +susunIsi() String
    }

    class AntreanPrioritas {
        -String nomorAntrean
        -String kategori
        +susunJudul() String
        +susunIsi() String
    }

    class JanjiTemuDosen {
        -String namaMahasiswa
        -String namaDosen
        +susunJudul() String
        +susunIsi() String
    }

    class AntreanKonsultasiAkademik {
        -String namaMahasiswa
        -String jenisKonsultasi
        +susunJudul() String
        +susunIsi() String
    }

    class MediaAntrean {
        <<interface>>
        +aktif() boolean
        +tampilkan(String judul, String isi) void
        +nama() String
    }

    class PrinterTiket {
        +aktif() boolean
        +tampilkan(String judul, String isi) void
        +nama() String
    }

    class LayarPanggil {
        +aktif() boolean
        +tampilkan(String judul, String isi) void
        +nama() String
    }

    class SuaraPanggilan {
        +aktif() boolean
        +tampilkan(String judul, String isi) void
        +nama() String
    }

    class NotifikasiAplikasi {
        +aktif() boolean
        +tampilkan(String judul, String isi) void
        +nama() String
    }

    class MediaWhatsApp {
        +aktif() boolean
        +tampilkan(String judul, String isi) void
        +nama() String
    }

    class MediaTidakAktif {
        +aktif() boolean
        +tampilkan(String judul, String isi) void
        +nama() String
    }

    class MediaFactory {
        +buatMedia(String namaMedia)$ MediaAntrean
        +bacaKonfigurasi()$ MediaAntrean
    }

    class Main {
        +main(String[] args)$ void
    }

    AntreanReguler --|> Antrean
    AntreanPrioritas --|> Antrean
    JanjiTemuDosen --|> Antrean
    AntreanKonsultasiAkademik --|> Antrean

    Antrean o--> MediaAntrean : menggunakan

    PrinterTiket ..|> MediaAntrean
    LayarPanggil ..|> MediaAntrean
    SuaraPanggilan ..|> MediaAntrean
    NotifikasiAplikasi ..|> MediaAntrean
    MediaWhatsApp ..|> MediaAntrean
    MediaTidakAktif ..|> MediaAntrean

    MediaFactory ..> MediaAntrean : membuat
    Main ..> MediaFactory : menggunakan
    Main ..> AntreanReguler : membuat
    Main ..> AntreanPrioritas : membuat
    Main ..> JanjiTemuDosen : membuat
</mermaid>
