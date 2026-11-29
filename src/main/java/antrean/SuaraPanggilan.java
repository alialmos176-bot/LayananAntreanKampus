
package antrean;

public class SuaraPanggilan implements MediaAntrean {

    @Override
    public boolean aktif() {
        return true;
    }

    @Override
    public void tampilkan(String judul, String isi) {
        System.out.println("=== SUARA PANGGILAN ===");
        System.out.println("Mengumumkan antrean melalui suara");
        System.out.println("Judul : " + judul);
        System.out.println("Isi   : " + isi);
        System.out.println("=======================");
    }

    @Override
    public String nama() {
        return "Suara Panggilan";
    }
}
