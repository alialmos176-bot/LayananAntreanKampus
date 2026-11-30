
from media_antrean import (
    LayarPanggil,
    NotifikasiAplikasi,
    MediaTidakAktif
)

from antrean import AntreanReguler


print("==================================")
print("     LAYANAN ANTREAN KAMPUS")
print("       BRIDGE PATTERN PYTHON")
print("==================================")


# 1. Menggunakan media utama
print("\n--- ANTREAN REGULER ---")

media_layar = LayarPanggil()

antrean = AntreanReguler(
    media_layar,
    "A001"
)

antrean.panggil()


# 2. Mengganti media saat program berjalan
print("\n--- PERGANTIAN MEDIA ---")

media_baru = NotifikasiAplikasi()

antrean.set_media(media_baru)

antrean.panggil()


# 3. Menguji fallback otomatis
print("\n--- PENGUJIAN FALLBACK ---")

media_tidak_aktif = MediaTidakAktif()
media_cadangan = NotifikasiAplikasi()

antrean.set_media(media_tidak_aktif)
antrean.set_media_cadangan(media_cadangan)

antrean.panggil()


print("\n==================================")
print("       PROGRAM SELESAI")
print("==================================")
