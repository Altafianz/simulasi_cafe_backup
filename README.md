# Project PBO Kelompok 5 — Coffee Shop

## Deskripsi

**Coffee Shop** merupakan project berbasis Java yang dikembangkan untuk memenuhi tugas mata kuliah Pemrograman Berorientasi Objek (PBO). Project ini mensimulasikan pengelolaan menu makanan, minuman, dan pesanan pada sebuah kedai kopi. Aplikasi berjalan di **console** (tanpa GUI) dan menerapkan pemisahan antara lapisan domain, service, dan UI.

## Hierarki Class

Hierarki class tetap dipertahankan:

```text
Menu
├── Makanan
│   ├── MakananBerat
│   └── MakananRingan
└── Minuman
    ├── MinumanCoffee
    └── MinumanNonCoffee
```

- `Menu` adalah **template** yang menyimpan nama, harga dasar, dan atribut default.
- Setiap subclass wajib mengimplementasikan `salin()` dan `hitungHarga()`.
- `kategoriRasa` (makanan) dan `isSoda` (minuman non-coffee) merupakan atribut tetap menu, bukan pilihan konsumen.

## Alur Pemesanan Konsumen

1. Konsumen memilih jenis menu: **makanan** atau **minuman**.
2. Daftar menu ditampilkan **hanya berupa nama**.
3. Konsumen memilih nama menu.
4. Sistem menyalin menu template, lalu konsumen memilih atribut:
   - Makanan berat: porsi, tingkat pedas, jenis lauk.
   - Makanan ringan: porsi, topping.
   - Minuman coffee: ukuran, penyajian, tingkat gula.
   - Minuman non-coffee: ukuran, penyajian.
5. **Harga dihitung dari atribut** yang dipilih melalui `hitungHarga()`.
6. Konsumen memasukkan jumlah.
7. Salinan menu yang sudah berisi atribut pilihan disimpan di `ItemPesanan`.
8. Konsumen memilih diskon, lalu pesanan di-checkout.

## Atribut dan Biaya Tambahan

Atribut yang dipilih konsumen menggunakan enum sehingga nilainya tervalidasi dan memiliki biaya tambahan.

| Enum | Nilai | Biaya Tambahan |
|---|---|---|
| `Porsi` | Kecil / Sedang / Besar | Rp0 / Rp3.000 / Rp6.000 |
| `JenisLauk` | Telur / Tahu & tempe / Bakso & sosis / Ayam / Ikan / Daging | Rp2.000 – Rp8.000 |
| `Topping` | Tanpa topping / Kacang / Cokelat / Keju / Oreo / Cokelat keju | Rp0 – Rp5.000 |
| `Ukuran` | XS / S / M / L | Rp0 / Rp2.000 / Rp4.000 / Rp6.000 |
| `TingkatPedas` | Tidak pedas / Sedang / Pedas | Rp0 / Rp1.000 / Rp2.000 |
| `Penyajian` | Panas / Dingin | Rp0 / Rp2.000 |
| `TingkatGula` | Tanpa gula / Sedikit gula / Gula normal | Rp0 |

## Diskon dan Pajak

- Interface `Diskon` memiliki tiga implementasi: `TanpaDiskon`, `DiskonPersen`, dan `DiskonNominal`.
- `DiskonPersen` hanya menerima nilai **0–100**.
- `DiskonNominal` hanya menerima nilai **>= 0**.
- Daftar pilihan diskon berada di `PesananService`, bukan di UI.
- Pajak dihitung setelah diskon dengan tarif **10%** (`Pesanan.PAJAK = 0.10`).

## Struktur Package

Seluruh class berada di package lowercase `coffeeshopmenu`:

```text
src/coffeeshopmenu/
├── Main.java                     # titik masuk program
├── AplikasiCoffeShop.java        # composition root + data awal
├── ConsoleUI.java                # lapisan UI console
├── InputHelper.java              # bantuan input console
│
├── Menu.java                     # abstrak: salin(), hitungHarga()
├── Makanan.java
├── MakananBerat.java
├── MakananRingan.java
├── Minuman.java
├── MinumanCoffee.java
├── MinumanNonCoffee.java
├── ItemPesanan.java
├── Pesanan.java
│
├── MenuRepository.java           # interface repository menu
├── KatalogMenu.java              # implementasi berbasis Map
├── PesananRepository.java        # interface repository pesanan
├── PesananRepositoryImpl.java    # implementasi berbasis ArrayList
├── MenuService.java              # logika bisnis katalog
├── PesananService.java           # logika bisnis pesanan
├── KodePesananGenerator.java     # satu-satunya penghitung kode pesanan
│
├── Diskon.java
├── DiskonPersen.java
├── DiskonNominal.java
├── TanpaDiskon.java
│
├── Porsi.java
├── JenisLauk.java
├── Topping.java
├── Ukuran.java
├── TingkatPedas.java
├── TingkatGula.java
├── Penyajian.java
│
├── CoffeShopException.java
├── HargaTidakValidException.java
├── JumlahTidakValidException.java
├── MenuTidakDitemukanException.java
└── DiskonTidakValidException.java
```

## Konsep PBO yang Diterapkan

- **Class dan Object:** objek menu, pesanan, item pesanan, dan service.
- **Encapsulation:** atribut `private` dengan getter/setter; daftar dikembalikan sebagai `Collections.unmodifiableList`.
- **Inheritance:** `Makanan`/`Minuman` mewarisi `Menu`, lalu dipecah lagi menjadi class konkret.
- **Polymorphism:** `salin()` dan `hitungHarga()` di-override oleh setiap subclass.
- **Abstract Class dan Method:** `Menu`, `Makanan`, dan `Minuman` tidak dapat diinstansiasi langsung.
- **Interface:** `Diskon`, `MenuRepository`, dan `PesananRepository`.
- **Enum:** seluruh atribut pilihan konsumen beserta biaya tambahannya.
- **Exception:** validasi domain melempar custom exception yang ditangkap lapisan UI.
- **Dependency Injection:** `MenuService` dan `PesananService` bergantung pada interface repository, bukan class konkret.
- **Pemisahan Concern:** domain, service, dan UI console dipisahkan agar logika bisnis dapat dipakai GUI nanti.

## Cara Menjalankan

1. Clone repository ini.
2. Buka project menggunakan IDE yang mendukung Java.
3. Jalankan `src/coffeeshopmenu/Main.java`.
4. Login sebagai:
   - **Admin** dengan password `admin123`, atau
   - **Konsumen** dengan memasukkan nama.
5. Ikuti alur pemesanan: pilih jenis → pilih nama menu → pilih atribut → lihat harga → masukkan jumlah → checkout.

Alternatif melalui terminal:

```bash
javac -d out src/coffeeshopmenu/*.java
java -cp out coffeeshopmenu.Main
```

## Tujuan Project

Project ini bertujuan memahami dan menerapkan konsep dasar Pemrograman Berorientasi Objek menggunakan Java melalui studi kasus sistem pemesanan kedai kopi, dengan penekanan pada pemisahan tanggung jawab antara domain, service, dan UI.
