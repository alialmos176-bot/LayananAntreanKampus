
package antrean;

public class AntreanReguler extends Antrean {

    private String nomorAntrean;

    public AntreanReguler(
            MediaAntrean media, String nomorAntrean) {
        super(media);
        this.nomorAntrean = nomorAntrean;
    }

    @Override
    public String susunJudul() {
        return "ANTREAN REGULER";
    }

    @Override
    public String susunIsi() {
        return "Nomor antrean Anda: " + nomorAntrean;
    }
}
