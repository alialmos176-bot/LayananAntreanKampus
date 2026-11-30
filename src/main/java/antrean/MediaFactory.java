
package antrean;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class MediaFactory {

    public static MediaAntrean buatMedia(String namaMedia) {

        if (namaMedia == null) {
            namaMedia = "layar";
        }

        if (namaMedia.equalsIgnoreCase("printer")) {
            return new PrinterTiket();
        }

        if (namaMedia.equalsIgnoreCase("layar")) {
            return new LayarPanggil();
        }

        if (namaMedia.equalsIgnoreCase("suara")) {
            return new SuaraPanggilan();
        }

        if (namaMedia.equalsIgnoreCase("notifikasi")) {
            return new NotifikasiAplikasi();
        }

        if (namaMedia.equalsIgnoreCase("whatsapp")) {
            return new MediaWhatsApp();
        }
if (namaMedia.equalsIgnoreCase("tidak_aktif")) {
    return new MediaTidakAktif();
}
        System.out.println(
                "Media tidak dikenal. Menggunakan Layar Panggil.");

        return new LayarPanggil();
    }

    public static MediaAntrean bacaKonfigurasi() {

        Properties properti = new Properties();

        try (FileInputStream file =
                new FileInputStream("config.properties")) {

            properti.load(file);

            String namaMedia =
                    properti.getProperty("media", "layar").trim();

            return buatMedia(namaMedia);

        } catch (IOException e) {

            System.out.println(
                    "Konfigurasi tidak ditemukan. "
                    + "Menggunakan Layar Panggil.");

            return new LayarPanggil();
        }
    }
}
