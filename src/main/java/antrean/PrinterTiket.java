
package antrean;

public class PrinterTiket implements MediaAntrean {

    @Override
    public boolean aktif() {
        return true;
    }

    @Override
    public void tampilkan(String judul, String isi) {
        System.out.println("=== PRINTER TIKET ===");
        System.out.println("Mencetak tiket antrean...");
        System.out.println("Judul : " + judul);
        System.out.println("Isi   : " + isi);
        System.out.println("=====================");
    }

    @Override
    public String nama() {
        return "Printer Tiket";
    }
}
