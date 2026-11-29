
package antrean;

public class MediaTidakAktif implements MediaAntrean {

    @Override
    public boolean aktif() {
        return false;
    }

    @Override
    public void tampilkan(String judul, String isi) {
        System.out.println("Media tidak dapat digunakan.");
    }

    @Override
    public String nama() {
        return "Media Tidak Aktif";
    }
}
