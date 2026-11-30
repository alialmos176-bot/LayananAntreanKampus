
from abc import ABC, abstractmethod


# Abstraction
class Antrean(ABC):

    def __init__(self, media):
        self.media = media
        self.media_cadangan = None

    def set_media(self, media):
        self.media = media

    def set_media_cadangan(self, media):
        self.media_cadangan = media

    def gunakan_media(self, target):
        if target is None:
            return False

        try:
            if not target.aktif():
                return False

            print("Media yang digunakan:", target.nama())

            target.tampilkan(
                self.susun_judul(),
                self.susun_isi()
            )

            return True

        except Exception as e:
            print("Media mengalami kegagalan:", e)
            return False

    def panggil(self):

        # Mencoba media utama
        if self.gunakan_media(self.media):
            return

        print("Media utama tidak aktif atau mengalami kegagalan.")

        # Memeriksa media cadangan
        if self.media_cadangan is None:
            print("Media cadangan tidak tersedia.")
            return

        print("Mengalihkan ke media cadangan.")

        # Mencoba media cadangan
        if self.gunakan_media(self.media_cadangan):
            self.set_media(self.media_cadangan)
        else:
            print("Media cadangan tidak tersedia atau mengalami kegagalan.")

    @abstractmethod
    def susun_judul(self):
        pass

    @abstractmethod
    def susun_isi(self):
        pass


# Refined Abstraction
class AntreanReguler(Antrean):

    def __init__(self, media, nomor_antrean):
        super().__init__(media)
        self.nomor_antrean = nomor_antrean

    def susun_judul(self):
        return "ANTREAN REGULER"

    def susun_isi(self):
        return "Nomor antrean Anda: " + self.nomor_antrean
