
package antrean;

public interface MediaAntrean {

    // Memeriksa apakah media dapat digunakan
    boolean aktif();

    // Menampilkan informasi antrean
    void tampilkan(String judul, String isi);

    // Mengambil nama media
    String nama();
}
