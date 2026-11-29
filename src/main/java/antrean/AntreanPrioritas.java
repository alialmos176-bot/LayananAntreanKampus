
package antrean;

public class AntreanPrioritas extends Antrean {

    private String nomorAntrean;
    private String kategori;

    public AntreanPrioritas(
            MediaAntrean media,
            String nomorAntrean,
            String kategori) {
        super(media);
        this.nomorAntrean = nomorAntrean;
        this.kategori = kategori;
    }

    @Override
    public String susunJudul() {
        return "ANTREAN PRIORITAS";
    }

    @Override
    public String susunIsi() {
        return "Nomor antrean: " + nomorAntrean
                + "\nKategori: " + kategori;
    }
}
