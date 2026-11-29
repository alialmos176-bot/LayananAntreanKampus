
package antrean;

public class JanjiTemuDosen extends Antrean {

    private String namaMahasiswa;
    private String namaDosen;

    public JanjiTemuDosen(
            MediaAntrean media,
            String namaMahasiswa,
            String namaDosen) {
        super(media);
        this.namaMahasiswa = namaMahasiswa;
        this.namaDosen = namaDosen;
    }

    @Override
    public String susunJudul() {
        return "JANJI TEMU DOSEN PA";
    }

    @Override
    public String susunIsi() {
        return "Mahasiswa: " + namaMahasiswa
                + "\nDosen PA: " + namaDosen;
    }
}
