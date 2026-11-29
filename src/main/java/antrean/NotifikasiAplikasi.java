
package antrean;

public class NotifikasiAplikasi implements MediaAntrean {

    @Override
    public boolean aktif() {
        return true;
    }

    @Override
    public void tampilkan(String judul, String isi) {
        System.out.println("=== NOTIFIKASI APLIKASI ===");
        System.out.println("Mengirim notifikasi antrean");
        System.out.println("Judul : " + judul);
        System.out.println("Isi   : " + isi);
        System.out.println("===========================");
    }

    @Override
    public String nama() {
        return "Notifikasi Aplikasi";
    }
}
