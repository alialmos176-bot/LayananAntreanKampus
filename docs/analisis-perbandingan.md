
# ANALISIS PERBANDINGAN M×N DAN M+N
## Sistem Layanan Antrean Kampus

### 1. Analisis Permasalahan

Sistem Layanan Antrean Kampus memiliki beberapa jenis antrean dan media pemanggilan. Setiap jenis antrean dapat menggunakan media yang berbeda.

Jika sistem dibuat tanpa Bridge Design Pattern, setiap kombinasi jenis antrean dan media harus ditangani secara terpisah. Hal ini dapat menyebabkan jumlah kelas bertambah ketika jenis antrean atau media baru ditambahkan.

Bridge Design Pattern mengatasi permasalahan tersebut dengan memisahkan Abstraction dan Implementor sehingga keduanya dapat dikembangkan secara independen.

### 2. Perbandingan Jumlah Kelas

Pada implementasi saat ini terdapat:

- 4 jenis antrean (Refined Abstraction).
- 5 media pemanggilan utama (Concrete Implementor).

MediaTidakAktif digunakan sebagai media pengujian fallback dan tidak dimasukkan dalam perhitungan lima media utama.

| Keterangan | Perhitungan | Jumlah |
|---|---:|---:|
| Tanpa Bridge (M×N) | 4 × 5 | 20 |
| Dengan Bridge (M+N) | 4 + 5 | 9 |
| Penghematan | 20 - 9 | 11 |
| Persentase penghematan | (11 ÷ 20) × 100% | 55% |

Berdasarkan perhitungan tersebut, pendekatan Bridge menghasilkan pengurangan 11 kelas kombinasi dibandingkan pendekatan M×N, atau sebesar 55%.

### 3. Proyeksi Pengembangan Dua Tahun

Sebagai gambaran pengembangan, diasumsikan dalam dua tahun sistem memiliki:

- 5 jenis antrean.
- 6 media pemanggilan.

| Keterangan | Perhitungan | Jumlah |
|---|---:|---:|
| Tanpa Bridge (M×N) | 5 × 6 | 30 |
| Dengan Bridge (M+N) | 5 + 6 | 11 |
| Penghematan | 30 - 11 | 19 |
| Persentase penghematan | (19 ÷ 30) × 100% | 63,33% |

Proyeksi tersebut menunjukkan bahwa semakin banyak jenis antrean dan media yang dikembangkan, semakin besar manfaat pemisahan menggunakan Bridge Design Pattern.

### 4. Alasan Memilih Bridge Design Pattern

Bridge Design Pattern dipilih karena sistem memiliki dua bagian yang dapat berkembang secara terpisah, yaitu jenis antrean dan media pemanggilan.

Alasan pemilihannya:

1. Memisahkan Abstraction dan Implementor.
2. Memungkinkan pergantian media tanpa mengubah kelas antrean.
3. Memudahkan penambahan jenis antrean baru.
4. Memudahkan penambahan media pemanggilan baru.
5. Mengurangi ketergantungan antarkelas.
6. Mendukung pengembangan dan pemeliharaan sistem.

### 5. Perbandingan dengan Design Pattern Lain

**a. Bridge Pattern**

Bridge digunakan untuk memisahkan dua hierarki yang dapat berkembang secara independen. Pola ini sesuai dengan sistem karena jenis antrean dan media pemanggilan memiliki variasi masing-masing.

**b. Adapter Pattern**

Adapter digunakan untuk menyesuaikan interface suatu kelas agar dapat bekerja dengan interface lain yang berbeda. Adapter lebih sesuai ketika sistem perlu mengintegrasikan komponen lama yang memiliki interface tidak sesuai.

**c. Strategy Pattern**

Strategy digunakan untuk mengganti algoritma atau perilaku tertentu secara dinamis. Strategy dapat digunakan untuk memilih perilaku pemanggilan, tetapi tidak secara khusus memisahkan dua hierarki seperti Bridge.

### 6. Kesimpulan Analisis

Berdasarkan kebutuhan sistem dan perbandingan jumlah kelas, Bridge Design Pattern merupakan pilihan yang tepat untuk Sistem Layanan Antrean Kampus.

Pola ini memisahkan jenis antrean dan media pemanggilan sehingga penambahan fitur dapat dilakukan dengan lebih terstruktur. Selain itu, sistem menjadi lebih mudah dikembangkan, diuji, dan dipelihara.
