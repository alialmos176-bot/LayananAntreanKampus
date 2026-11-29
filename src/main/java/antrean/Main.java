
package antrean;

public class Main {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("     LAYANAN ANTREAN KAMPUS");
        System.out.println("          BRIDGE PATTERN");
        System.out.println("==================================");

        // Media berdasarkan konfigurasi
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

        // Pengujian fallback
        
        // Pengujian fallback
        System.out.println("\n--- PENGUJIAN FALLBACK ---");

        Antrean pengujian =
                new AntreanReguler(
                        new MediaTidakAktif(), "A002");

        // Media cadangan diberikan dari luar
        pengujian.setMediaCadangan(
                new NotifikasiAplikasi());

        pengujian.panggil();


        System.out.println("\n==================================");
        System.out.println("      PROGRAM SELESAI");
        System.out.println("==================================");
    }
}
