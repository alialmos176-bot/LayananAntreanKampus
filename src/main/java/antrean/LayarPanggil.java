
package antrean;

public class LayarPanggil implements MediaAntrean {

    @Override
    public boolean aktif() {
        return true;
    }

    @Override
    public void tampilkan(String judul, String isi) {
        System.out.println("=== LAYAR PANGGIL ===");
        System.out.println("Menampilkan informasi antrean");
        System.out.println("Judul : " + judul);
        System.out.println("Isi   : " + isi);
        System.out.println("=====================");
    }

    @Override
    public String nama() {
        return "Layar Panggil";
    }
}
