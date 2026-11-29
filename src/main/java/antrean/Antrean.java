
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

    public void panggil() {

        if (media == null || !media.aktif()) {

            System.out.println(
                    "Media utama tidak aktif.");

            if (mediaCadangan == null
                    || !mediaCadangan.aktif()) {

                System.out.println(
                        "Media cadangan tidak tersedia.");
                return;
            }

            System.out.println(
                    "Mengalihkan ke media cadangan.");

            setMedia(mediaCadangan);
        }

        System.out.println(
                "Media yang digunakan: " + media.nama());

        media.tampilkan(susunJudul(), susunIsi());
    }

    public abstract String susunJudul();

    public abstract String susunIsi();
}
