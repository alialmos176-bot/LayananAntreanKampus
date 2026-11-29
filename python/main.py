from media_antrean import LayarPanggil, NotifikasiAplikasi
from antrean import AntreanReguler


print("==================================")
print("     LAYANAN ANTREAN KAMPUS")
print("       BRIDGE PATTERN PYTHON")
print("==================================")


# Menggunakan Concrete Implementor 1
print("\n--- ANTREAN REGULER ---")

media_layar = LayarPanggil()

antrean = AntreanReguler(
    media_layar,
    "A001"
)

antrean.panggil()


# Mengganti media saat program berjalan
print("\n--- PERGANTIAN MEDIA ---")

media_baru = NotifikasiAplikasi()

antrean.set_media(media_baru)

antrean.panggil()


print("\n==================================")
print("       PROGRAM SELESAI")
print("==================================")