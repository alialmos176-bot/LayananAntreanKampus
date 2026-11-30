
package antrean;

public class Main {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("     LAYANAN ANTREAN KAMPUS");
        System.out.println("          BRIDGE PATTERN");
        System.out.println("==================================");

        // Media utama dipilih melalui Factory
        MediaAntrean media =
                MediaFactory.bacaKonfigurasi();

        // Antrean reguler
        System.out.println("\n--- ANTREAN REGULER ---");

        Antrean reguler =
                new AntreanReguler(media, "A001");

        reguler.panggil();

        // Antrean prioritas
        System.out.println("\n--- ANTREAN PRIORITAS ---");

        Antrean prioritas =
                new AntreanPrioritas(
                        media, "P001", "Lansia");

        prioritas.panggil();

        // Janji temu dosen
        System.out.println("\n--- JANJI TEMU DOSEN ---");

        Antrean janji =
                new JanjiTemuDosen(
                        media,
                        "Mahasiswa A",
                        "Dosen Pembimbing");

        janji.panggil();

        // Pengujian fallback melalui Factory
        System.out.println("\n--- PENGUJIAN FALLBACK ---");

        MediaAntrean mediaTidakAktif =
                MediaFactory.buatMedia("tidak_aktif");

        MediaAntrean mediaCadangan =
                MediaFactory.buatMedia("notifikasi");

        Antrean pengujian =
                new AntreanReguler(
                        mediaTidakAktif, "A002");

        pengujian.setMediaCadangan(mediaCadangan);

        pengujian.panggil();

        System.out.println("\n==================================");
        System.out.println("      PROGRAM SELESAI");
        System.out.println("==================================");
    }
}
