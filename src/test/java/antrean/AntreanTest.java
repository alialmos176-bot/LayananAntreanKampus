
package antrean;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AntreanTest {

    // Mock Implementor untuk pengujian
    static class MockMedia implements MediaAntrean {

        private boolean statusAktif;
        private String judul;
        private String isi;

        public MockMedia(boolean statusAktif) {
            this.statusAktif = statusAktif;
        }

        @Override
        public boolean aktif() {
            return statusAktif;
        }

        @Override
        public void tampilkan(String judul, String isi) {
            this.judul = judul;
            this.isi = isi;
        }

        @Override
        public String nama() {
            return "Mock Media";
        }
    }

    // Mock Implementor yang sengaja mengalami exception
    static class MockMediaError implements MediaAntrean {

        @Override
        public boolean aktif() {
            return true;
        }

        @Override
        public void tampilkan(String judul, String isi) {
            throw new RuntimeException("Media utama mengalami kerusakan");
        }

        @Override
        public String nama() {
            return "Mock Media Error";
        }
    }

    // 1. Menguji judul antrean reguler
    @Test
    public void testJudulAntreanReguler() {
        Antrean antrean =
            new AntreanReguler(new MockMedia(true), "A001");

        assertEquals("ANTREAN REGULER", antrean.susunJudul());
    }

    // 2. Menguji isi nomor antrean
    @Test
    public void testIsiAntreanReguler() {
        Antrean antrean =
            new AntreanReguler(new MockMedia(true), "A001");

        assertEquals("Nomor antrean Anda: A001", antrean.susunIsi());
    }

    // 3. Menguji pergantian media
    @Test
    public void testPergantianMedia() {
        Antrean antrean =
            new AntreanReguler(new MockMedia(true), "A002");

        MockMedia mediaBaru = new MockMedia(true);
        antrean.setMedia(mediaBaru);

        assertSame(mediaBaru, antrean.media);
    }

    // 4. Menguji media tidak aktif
    @Test
    public void testMediaTidakAktif() {
        MediaAntrean media = new MockMedia(false);

        assertFalse(media.aktif());
    }

    // 5. Menguji pemanggilan antrean menggunakan Mock Media
    @Test
    public void testPanggilAntrean() {
        MockMedia media = new MockMedia(true);

        Antrean antrean =
            new AntreanReguler(media, "A003");

        antrean.panggil();

        assertEquals("ANTREAN REGULER", media.judul);
        assertEquals("Nomor antrean Anda: A003", media.isi);
    }

    // 6. Menguji fallback ketika media utama tidak aktif
    @Test
    public void testFallbackOtomatis() {
        MockMedia mediaUtama = new MockMedia(false);
        MockMedia mediaCadangan = new MockMedia(true);

        Antrean antrean =
            new AntreanReguler(mediaUtama, "A004");

        antrean.setMediaCadangan(mediaCadangan);
        antrean.panggil();

        assertEquals("ANTREAN REGULER", mediaCadangan.judul);
        assertEquals("Nomor antrean Anda: A004", mediaCadangan.isi);
        assertSame(mediaCadangan, antrean.media);
    }

    // 7. Menguji fallback ketika media utama mengalami exception
    @Test
    public void testFallbackKetikaException() {
        MockMediaError mediaUtama = new MockMediaError();
        MockMedia mediaCadangan = new MockMedia(true);

        Antrean antrean =
            new AntreanReguler(mediaUtama, "A005");

        antrean.setMediaCadangan(mediaCadangan);
        antrean.panggil();

        assertEquals("ANTREAN REGULER", mediaCadangan.judul);
        assertEquals("Nomor antrean Anda: A005", mediaCadangan.isi);
        assertSame(mediaCadangan, antrean.media);
    }
}
