# Galeri Hewan — Praktikum PBOL Pertemuan 9

Aplikasi desktop berbasis **Java Swing** untuk Praktikum Pemrograman Berorientasi Objek Lanjutan (PBOL) Pertemuan 9 (*Menus, Mouse Events & Project Preparation*).

Aplikasi menampilkan tiga kartu hewan (**Anjing**, **Kucing**, dan **Hamster**) yang dapat berinteraksi dengan pengguna melalui **Menu Bar**, **Mouse Event** (hover, klik kiri, dan klik kanan), **Tombol Sapa**, serta **Konfirmasi Keluar**.

## Struktur Project

```text
PBOL_Pertemuan9_251402066_BayuPranoto/
├── src/
│   └── Main.java
├── .gitignore
├── dog.jpg
├── cat.jpg
├── hamster.jpg
└── README.md
```

## Daftar File Gambar

Letakkan ketiga file gambar berikut pada root folder project (format JPEG):
- `dog.jpg` — Gambar Anjing (otomatis di-resize ke `190 × 190` piksel tanpa crop)
- `cat.jpg` — Gambar Kucing (otomatis di-resize ke `190 × 190` piksel tanpa crop)
- `hamster.jpg` — Gambar Hamster (otomatis di-resize ke `190 × 190` piksel tanpa crop)

Apabila salah satu file gambar tidak ditemukan, aplikasi tetap berjalan tanpa error dan menampilkan kotak pengganti berlatar abu-abu bertuliskan `[nama file tidak ditemukan]`.

## Fitur Aplikasi

- **JFrame & Look and Feel**: Class `Main` mewarisi `JFrame`, berjudul `"Galeri Hewan"`, berukuran `750 × 480` piksel, tampil di tengah layar, menggunakan `BorderLayout`, serta System Look and Feel bawaan sistem operasi.
- **Menu Bar**:
  - **File**: `Sapa Semua Hewan` (`Ctrl+S`), garis pemisah (*separator*), dan `Keluar` (`Ctrl+Q`).
  - **Bantuan**: `Cara Interaksi` (`F1`) menampilkan dialog **Petunjuk** berisi tiga poin panduan.
- **Kartu Hewan**: Panel `GridLayout(1, 3)` berlatar putih dengan padding di keempat sisi, menampilkan Anjing (`Guk Guk`), Kucing (`Meow Meow`), dan Hamster (`Ciittt Cittt`) yang seluruhnya dibuat melalui satu method berparameter `buatKartuHewan(...)`.
- **Mouse Event**:
  - **Hover masuk (`mouseEntered`)**: Border biru muncul di sekeliling gambar, warna teks suara berubah biru, dan tanda seru (`!`) ditambahkan.
  - **Hover keluar (`mouseExited`)**: Border, warna teks, dan isi teks suara kembali normal.
  - **Klik kiri (`mouseClicked`)**: Menampilkan dialog sapaan unik untuk masing-masing hewan (`Sapa Anjing`, `Sapa Kucing`, `Sapa Hamster`).
  - **Kursor tangan (`HAND_CURSOR`)** saat diarahkan ke gambar hewan dan tombol sapa.
- **Tombol `Sapa Mereka!`**: Membentang selebar jendela di bagian bawah, menampilkan dialog `"Sapaan Terkirim"` berisi empat baris sapaan.
- **Konfirmasi Keluar Terpadu**: Tombol `X` pada jendela (`WindowAdapter`) dan menu item `Keluar` (`ActionListener`) memanggil satu method `konfirmasiKeluar()` yang sama dengan pilihan **Ya** / **Tidak**.
- **Improvisasi Tambahan**: Ikon kustom pada frame, shortcut keyboard (`Ctrl+S`, `Ctrl+Q`, `F1`) & mnemonic (`Alt+F`, `Alt+B`), tooltip informatif, serta popup menu klik kanan (`Sapa` & `Info`) pada setiap gambar hewan.

## Prasyarat

- Java Development Kit (**JDK 17+** atau **JDK 21**).

## Cara Menjalankan Project

Buka terminal pada root folder project (`PBOL_Pertemuan9_251402066_BayuPranoto`), lalu jalankan perintah berikut:

```bash
javac -d out src/Main.java
java -cp out Main
```

Atau langsung menjalankan file sumber (JDK 11+):

```bash
java src/Main.java
```

Atau langsung klik **Run** pada `src/Main.java` di IDE — aplikasi secara otomatis mendeteksi file `dog.jpg`, `cat.jpg`, dan `hamster.jpg` baik saat dijalankan dari root folder project maupun dari dalam folder `src/`.
