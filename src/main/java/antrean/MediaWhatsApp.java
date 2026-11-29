package antrean;

public class MediaWhatsApp implements MediaAntrean {

    @Override
    public boolean aktif() {
        return true;
    }

    @Override
    public void tampilkan(String judul, String isi) {
        System.out.println("=== NOTIFIKASI WHATSAPP ===");
        System.out.println("Mengirim informasi antrean melalui WhatsApp");
        System.out.println("Judul: " + judul);
        System.out.println("Isi: " + isi);
        System.out.println("===========================");
    }

    @Override
    public String nama() {
        return "Notifikasi WhatsApp";
    }
}