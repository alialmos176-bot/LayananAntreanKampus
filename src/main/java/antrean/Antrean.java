
package antrean;

public abstract class Antrean {

    protected MediaAntrean media;
    protected MediaAntrean mediaCadangan;

    public Antrean(MediaAntrean media) {
        this.media = media;
    }

    public void setMedia(MediaAntrean media) {
        this.media = media;
    }

    public void setMediaCadangan(MediaAntrean cadangan) {
        this.mediaCadangan = cadangan;
    }

    // Mencoba menggunakan media dan menangani kegagalan.
    private boolean gunakanMedia(
            MediaAntrean target,
            String judul,
            String isi) {

        if (target == null) {
            return false;
        }

        try {
            if (!target.aktif()) {
                return false;
            }

            System.out.println(
                    "Media yang digunakan: " + target.nama());

            target.tampilkan(judul, isi);

            return true;

        } catch (RuntimeException e) {
            System.out.println(
                    "Media mengalami kegagalan: " + e.getMessage());

            return false;
        }
    }

    public void panggil() {

        String judul = susunJudul();
        String isi = susunIsi();

        // Mencoba media utama terlebih dahulu.
        if (gunakanMedia(media, judul, isi)) {
            return;
        }

        System.out.println(
                "Media utama tidak aktif atau mengalami kegagalan.");

        // Memeriksa ketersediaan media cadangan.
        if (mediaCadangan == null) {
            System.out.println(
                    "Media cadangan tidak tersedia.");
            return;
        }

        System.out.println(
                "Mengalihkan ke media cadangan.");

        // Mencoba menggunakan media cadangan.
        if (gunakanMedia(mediaCadangan, judul, isi)) {

            // Media cadangan menjadi media aktif.
            setMedia(mediaCadangan);

        } else {
            System.out.println(
                    "Media cadangan tidak tersedia atau mengalami kegagalan.");
        }
    }

    public abstract String susunJudul();

    public abstract String susunIsi();
}
