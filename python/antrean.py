from abc import ABC, abstractmethod


# Abstraction
class Antrean(ABC):

    def __init__(self, media):
        self.media = media

    def set_media(self, media):
        self.media = media

    def panggil(self):
        if self.media is None or not self.media.aktif():
            print("Media utama tidak aktif.")
            return

        print("Media yang digunakan:", self.media.nama())

        self.media.tampilkan(
            self.susun_judul(),
            self.susun_isi()
        )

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