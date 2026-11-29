package antrean;

public class AntreanKonsultasiAkademik extends Antrean {

    private String namaMahasiswa;
    private String namaPetugas;
    private String topikKonsultasi;

    public AntreanKonsultasiAkademik(
            MediaAntrean media,
            String namaMahasiswa,
            String namaPetugas,
            String topikKonsultasi) {

        super(media);
        this.namaMahasiswa = namaMahasiswa;
        this.namaPetugas = namaPetugas;
        this.topikKonsultasi = topikKonsultasi;
    }

    @Override
    public String susunJudul() {
        return "ANTREAN KONSULTASI AKADEMIK";
    }

    @Override
    public String susunIsi() {
        return "Mahasiswa: " + namaMahasiswa
                + "\nPetugas: " + namaPetugas
                + "\nTopik: " + topikKonsultasi;
    }
}