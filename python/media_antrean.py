from abc import ABC, abstractmethod


# Implementor Interface
class MediaAntrean(ABC):

    @abstractmethod
    def aktif(self):
        pass

    @abstractmethod
    def tampilkan(self, judul, isi):
        pass

    @abstractmethod
    def nama(self):
        pass


# Concrete Implementor 1
class LayarPanggil(MediaAntrean):

    def aktif(self):
        return True

    def tampilkan(self, judul, isi):
        print("=== LAYAR PANGGIL ===")
        print("Menampilkan informasi antrean")
        print("Judul :", judul)
        print("Isi   :", isi)
        print("=====================")

    def nama(self):
        return "Layar Panggil"


# Concrete Implementor 2
class NotifikasiAplikasi(MediaAntrean):

    def aktif(self):
        return True

    def tampilkan(self, judul, isi):
        print("=== NOTIFIKASI APLIKASI ===")
        print("Mengirim notifikasi antrean")
        print("Judul :", judul)
        print("Isi   :", isi)
        print("===========================")

    def nama(self):
        return "Notifikasi Aplikasi"
    
# Concrete Implementor 3 - Media Tidak Aktif
class MediaTidakAktif(MediaAntrean):

    def aktif(self):
        return False

    def tampilkan(self, judul, isi):
        print("Media tidak dapat digunakan.")

    def nama(self):
        return "Media Tidak Aktif"
