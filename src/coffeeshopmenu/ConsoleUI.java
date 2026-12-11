package coffeeshopmenu;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/**
 * Lapisan UI console untuk aplikasi coffee shop.
 *
 * Class ini hanya menangani input/output dan pemanggilan service. Seluruh
 * logika bisnis berada di {@link MenuService} dan {@link PesananService}
 * sehingga dapat dipakai kembali oleh GUI di masa depan.
 */
public class ConsoleUI {
    private static final String PASSWORD_ADMIN = "admin123";

    private final MenuService menuService;
    private final PesananService pesananService;
    private final Scanner scanner;

    /**
     * @param menuService    service katalog menu
     * @param pesananService service pesanan
     * @param scanner        sumber input console
     */
    public ConsoleUI(MenuService menuService, PesananService pesananService, Scanner scanner) {
        this.menuService = menuService;
        this.pesananService = pesananService;
        this.scanner = scanner;
    }

    /**
     * Menampilkan menu login berulang sampai pengguna keluar.
     */
    public void jalankan() {
        System.out.println("========================================");
        System.out.println("     SELAMAT DATANG DI COFFEE SHOP      ");
        System.out.println("========================================");

        boolean berjalan = true;
        while (berjalan) {
            tampilkanMenuLogin();
            int pilihan = InputHelper.bacaInt(scanner, "Pilih: ", 0, 2);

            switch (pilihan) {
                case 1:
                    loginAdmin();
                    break;
                case 2:
                    loginKonsumen();
                    break;
                case 0:
                    berjalan = false;
                    System.out.println("\nTerima kasih telah berkunjung. Sampai jumpa!");
                    break;
                default:
                    System.out.println("Pilihan tidak dikenal.");
                    break;
            }
        }
    }

    private void tampilkanMenuLogin() {
        System.out.println("\n=== MENU LOGIN ===");
        System.out.println("1. Login sebagai Admin");
        System.out.println("2. Login sebagai Konsumen");
        System.out.println("0. Keluar");
    }

    // ================== LOGIN ==================

    private void loginAdmin() {
        String password = InputHelper.bacaTeks(scanner, "Masukkan password admin: ");
        if (!PASSWORD_ADMIN.equals(password)) {
            System.out.println("  [!] Password salah.");
            return;
        }
        System.out.println("\nLogin berhasil. Selamat datang, Admin!");
        menuAdmin();
    }

    private void loginKonsumen() {
        String nama = InputHelper.bacaTeks(scanner, "Masukkan nama Anda: ");
        System.out.println("\nSelamat datang, " + nama + "!");
        menuKonsumen(nama);
    }

    // ================== MENU ADMIN ==================

    private void menuAdmin() {
        boolean berjalan = true;
        while (berjalan) {
            System.out.println("\n=== MENU ADMIN ===");
            System.out.println("1. Lihat daftar menu");
            System.out.println("2. Tambah makanan");
            System.out.println("3. Tambah minuman");
            System.out.println("4. Ubah menu");
            System.out.println("5. Hapus menu");
            System.out.println("6. Lihat semua pesanan");
            System.out.println("0. Logout");
            int pilihan = InputHelper.bacaInt(scanner, "Pilih: ", 0, 6);

            switch (pilihan) {
                case 1:
                    tampilkanDetailSemuaMenu();
                    break;
                case 2:
                    tambahMakanan();
                    break;
                case 3:
                    tambahMinuman();
                    break;
                case 4:
                    ubahMenu();
                    break;
                case 5:
                    hapusMenu();
                    break;
                case 6:
                    lihatSemuaPesanan();
                    break;
                case 0:
                    berjalan = false;
                    System.out.println("Logout berhasil.");
                    break;
                default:
                    System.out.println("Pilihan tidak dikenal.");
                    break;
            }
        }
    }

    private void tambahMakanan() {
        System.out.println("\n--- Tambah Makanan ---");
        try {
            Makanan makanan = buatMakananDariInput();
            menuService.tambahMakanan(makanan);
            System.out.println("Makanan berhasil ditambahkan.");
        } catch (CoffeShopException e) {
            System.out.println("  [!] " + e.getMessage());
        }
    }

    private void tambahMinuman() {
        System.out.println("\n--- Tambah Minuman ---");
        try {
            Minuman minuman = buatMinumanDariInput();
            menuService.tambahMinuman(minuman);
            System.out.println("Minuman berhasil ditambahkan.");
        } catch (CoffeShopException e) {
            System.out.println("  [!] " + e.getMessage());
        }
    }

    private void ubahMenu() {
        if (menuService.isKosong()) {
            System.out.println("Belum ada menu yang dapat diubah.");
            return;
        }

        int jenis = pilihJenisMenu();
        if (jenis == 0) {
            return;
        }

        try {
            if (jenis == 1) {
                if (menuService.getJumlahMakanan() == 0) {
                    System.out.println("Belum ada makanan yang dapat diubah.");
                    return;
                }
                tampilkanNamaMakanan();
                String nama = InputHelper.bacaTeks(scanner, "Pilih nama makanan yang diubah: ");
                System.out.println("\nMasukkan data baru:");
                Makanan makananBaru = buatMakananDariInput();
                menuService.ubahMakanan(nama, makananBaru);
                System.out.println("Makanan berhasil diubah.");
            } else {
                if (menuService.getJumlahMinuman() == 0) {
                    System.out.println("Belum ada minuman yang dapat diubah.");
                    return;
                }
                tampilkanNamaMinuman();
                String nama = InputHelper.bacaTeks(scanner, "Pilih nama minuman yang diubah: ");
                System.out.println("\nMasukkan data baru:");
                Minuman minumanBaru = buatMinumanDariInput();
                menuService.ubahMinuman(nama, minumanBaru);
                System.out.println("Minuman berhasil diubah.");
            }
        } catch (CoffeShopException e) {
            System.out.println("  [!] " + e.getMessage());
        }
    }

    private void hapusMenu() {
        if (menuService.isKosong()) {
            System.out.println("Belum ada menu yang dapat dihapus.");
            return;
        }

        int jenis = pilihJenisMenu();
        if (jenis == 0) {
            return;
        }

        try {
            if (jenis == 1) {
                if (menuService.getJumlahMakanan() == 0) {
                    System.out.println("Belum ada makanan yang dapat dihapus.");
                    return;
                }
                tampilkanNamaMakanan();
                String nama = InputHelper.bacaTeks(scanner, "Pilih nama makanan yang dihapus: ");
                Makanan makanan = menuService.cariMakanan(nama);
                if (InputHelper.bacaYaTidak(scanner,
                        "Yakin ingin menghapus " + makanan.getNamaMenu() + "?")) {
                    menuService.hapusMakanan(nama);
                    System.out.println("Makanan berhasil dihapus.");
                } else {
                    System.out.println("Penghapusan dibatalkan.");
                }
            } else {
                if (menuService.getJumlahMinuman() == 0) {
                    System.out.println("Belum ada minuman yang dapat dihapus.");
                    return;
                }
                tampilkanNamaMinuman();
                String nama = InputHelper.bacaTeks(scanner, "Pilih nama minuman yang dihapus: ");
                Minuman minuman = menuService.cariMinuman(nama);
                if (InputHelper.bacaYaTidak(scanner,
                        "Yakin ingin menghapus " + minuman.getNamaMenu() + "?")) {
                    menuService.hapusMinuman(nama);
                    System.out.println("Minuman berhasil dihapus.");
                } else {
                    System.out.println("Penghapusan dibatalkan.");
                }
            }
        } catch (CoffeShopException e) {
            System.out.println("  [!] " + e.getMessage());
        }
    }

    private void lihatSemuaPesanan() {
        List<Pesanan> daftarPesanan = pesananService.getSemuaPesanan();
        if (daftarPesanan.isEmpty()) {
            System.out.println("Belum ada pesanan.");
            return;
        }

        System.out.println("=== SEMUA PESANAN (" + daftarPesanan.size() + ") ===");
        for (Pesanan pesanan : daftarPesanan) {
            cetakPesanan(pesanan);
            System.out.println();
        }
        System.out.println("Total pendapatan: " + formatRupiah(pesananService.getTotalPendapatan()));
    }

    // ================== MENU KONSUMEN ==================

    private void menuKonsumen(String nama) {
        boolean berjalan = true;
        while (berjalan) {
            System.out.println("\n=== MENU KONSUMEN ===");
            System.out.println("1. Lihat daftar menu");
            System.out.println("2. Pesan makanan/minuman");
            System.out.println("3. Lihat pesanan saya");
            System.out.println("0. Logout");
            int pilihan = InputHelper.bacaInt(scanner, "Pilih: ", 0, 3);

            switch (pilihan) {
                case 1:
                    tampilkanNamaSemuaMenu();
                    break;
                case 2:
                    buatPesanan(nama);
                    break;
                case 3:
                    lihatPesananSaya(nama);
                    break;
                case 0:
                    berjalan = false;
                    System.out.println("Logout berhasil.");
                    break;
                default:
                    System.out.println("Pilihan tidak dikenal.");
                    break;
            }
        }
    }

    /**
     * Alur pemesanan baru:
     * pilih jenis -> pilih nama menu -> pilih atribut -> hitung harga -> jumlah.
     *
     * Seluruh alur dibungkus try/catch agar exception bisnis dari service
     * ditampilkan sebagai pesan ramah pengguna.
     */
    private void buatPesanan(String namaPemesan) {
        if (menuService.isKosong()) {
            System.out.println("Menu masih kosong. Silakan tunggu admin menambahkan menu.");
            return;
        }

        Pesanan pesanan = pesananService.buatPesanan(namaPemesan);
        boolean memesan = true;

        while (memesan) {
            System.out.println("\n--- Tambah Item ---");
            System.out.println("1. Tambah makanan");
            System.out.println("2. Tambah minuman");
            System.out.println("0. Selesai & checkout");
            int pilihan = InputHelper.bacaInt(scanner, "Pilih: ", 0, 2);

            try {
                switch (pilihan) {
                    case 1:
                        pesanMakanan(pesanan);
                        break;
                    case 2:
                        pesanMinuman(pesanan);
                        break;
                    case 0:
                        memesan = false;
                        break;
                    default:
                        System.out.println("Pilihan tidak dikenal.");
                        break;
                }
            } catch (MenuTidakDitemukanException e) {
                System.out.println("  [!] " + e.getMessage());
            } catch (JumlahTidakValidException e) {
                System.out.println("  [!] " + e.getMessage());
            } catch (HargaTidakValidException e) {
                System.out.println("  [!] " + e.getMessage());
            } catch (CoffeShopException e) {
                System.out.println("  [!] " + e.getMessage());
            }
        }

        if (pesanan.isKosong()) {
            System.out.println("Tidak ada item yang dipesan. Pesanan dibatalkan.");
            return;
        }

        pilihDiskon(pesanan);

        try {
            pesananService.simpan(pesanan);
            System.out.println("\nPesanan berhasil dibuat!");
            cetakPesanan(pesanan);
        } catch (CoffeShopException e) {
            System.out.println("  [!] " + e.getMessage());
        }
    }

    private void pesanMakanan(Pesanan pesanan) {
        if (menuService.getJumlahMakanan() == 0) {
            System.out.println("Belum ada makanan.");
            return;
        }

        tampilkanNamaMakanan();
        String nama = InputHelper.bacaTeks(scanner, "Pilih nama makanan: ");
        Makanan salinan = menuService.cariMakanan(nama).salin();

        System.out.println("\nAtribut untuk " + salinan.getNamaMenu() + ":");
        salinan.setPorsi(InputHelper.bacaEnum(scanner, "Pilih porsi:", Porsi.values()));

        if (salinan instanceof MakananBerat) {
            MakananBerat berat = (MakananBerat) salinan;
            berat.setTingkatPedas(InputHelper.bacaEnum(scanner,
                    "Pilih tingkat pedas:", TingkatPedas.values()));
            berat.setJenisLauk(InputHelper.bacaEnum(scanner,
                    "Pilih jenis lauk:", JenisLauk.values()));
        } else if (salinan instanceof MakananRingan) {
            MakananRingan ringan = (MakananRingan) salinan;
            ringan.setTopping(InputHelper.bacaEnum(scanner,
                    "Pilih topping:", Topping.values()));
        }

        tampilkanHargaDanTambahkan(pesanan, salinan);
    }

    private void pesanMinuman(Pesanan pesanan) {
        if (menuService.getJumlahMinuman() == 0) {
            System.out.println("Belum ada minuman.");
            return;
        }

        tampilkanNamaMinuman();
        String nama = InputHelper.bacaTeks(scanner, "Pilih nama minuman: ");
        Minuman salinan = menuService.cariMinuman(nama).salin();

        System.out.println("\nAtribut untuk " + salinan.getNamaMenu() + ":");
        salinan.setUkuran(InputHelper.bacaEnum(scanner, "Pilih ukuran:", Ukuran.values()));
        salinan.setJenisPenyajian(InputHelper.bacaEnum(scanner,
                "Pilih jenis penyajian:", Penyajian.values()));

        if (salinan instanceof MinumanCoffee) {
            MinumanCoffee coffee = (MinumanCoffee) salinan;
            coffee.setGula(InputHelper.bacaEnum(scanner,
                    "Pilih tingkat gula:", TingkatGula.values()));
        } else if (salinan instanceof MinumanNonCoffee) {
            MinumanNonCoffee nonCoffee = (MinumanNonCoffee) salinan;
            System.out.println("Soda: " + (nonCoffee.isSoda() ? "ya" : "tidak")
                    + " (atribut tetap menu)");
        }

        tampilkanHargaDanTambahkan(pesanan, salinan);
    }

    /**
     * Menampilkan harga hasil perhitungan atribut, lalu meminta jumlah.
     * Jumlah yang tidak valid akan dilempar oleh service/domain dan ditangkap
     * oleh alur pemesanan di {@link #buatPesanan(String)}.
     */
    private void tampilkanHargaDanTambahkan(Pesanan pesanan, Menu salinan) {
        double harga = salinan.hitungHarga();
        System.out.println("Harga sesuai atribut: " + formatRupiah(harga));
        int jumlah = InputHelper.bacaInt(scanner, "Jumlah: ");
        pesananService.tambahItem(pesanan, salinan, jumlah);
        System.out.println(salinan.getNamaMenu() + " x" + jumlah + " ditambahkan.");
    }

    private void pilihDiskon(Pesanan pesanan) {
        List<Diskon> pilihan = pesananService.getPilihanDiskon();
        System.out.println("\n--- Pilih Diskon ---");
        for (int i = 0; i < pilihan.size(); i++) {
            System.out.println((i + 1) + ". " + pilihan.get(i).getNama());
        }
        int pilihanPengguna = InputHelper.bacaInt(scanner, "Pilih: ", 1, pilihan.size());
        pesananService.terapkanDiskon(pesanan, pilihan.get(pilihanPengguna - 1));
    }

    private void lihatPesananSaya(String nama) {
        List<Pesanan> pesananSaya = pesananService.getPesananByNama(nama);
        if (pesananSaya.isEmpty()) {
            System.out.println("Anda belum memiliki pesanan.");
            return;
        }

        System.out.println("=== PESANAN " + nama.toUpperCase() + " (" + pesananSaya.size() + ") ===");
        for (Pesanan pesanan : pesananSaya) {
            cetakPesanan(pesanan);
            System.out.println();
        }
    }

    // ================== METHOD BANTU ==================

    private Makanan buatMakananDariInput() {
        String nama = InputHelper.bacaTeks(scanner, "Nama makanan: ");
        // Harga sengaja dibaca tanpa validasi di helper agar domain yang
        // melempar HargaTidakValidException dan UI yang menangkapnya.
        double harga = InputHelper.bacaDouble(scanner, "Harga dasar: ");
        String rasa = InputHelper.bacaTeks(scanner, "Kategori rasa: ");
        Porsi porsi = InputHelper.bacaEnum(scanner, "Porsi default:", Porsi.values());

        System.out.println("Jenis makanan:");
        System.out.println("1. Makanan berat");
        System.out.println("2. Makanan ringan");
        int jenis = InputHelper.bacaInt(scanner, "Pilih: ", 1, 2);

        if (jenis == 1) {
            TingkatPedas pedas = InputHelper.bacaEnum(scanner,
                    "Tingkat pedas default:", TingkatPedas.values());
            JenisLauk lauk = InputHelper.bacaEnum(scanner,
                    "Jenis lauk default:", JenisLauk.values());
            return new MakananBerat(nama, harga, rasa, porsi, pedas, lauk);
        }

        Topping topping = InputHelper.bacaEnum(scanner, "Topping default:", Topping.values());
        return new MakananRingan(nama, harga, rasa, porsi, topping);
    }

    private Minuman buatMinumanDariInput() {
        String nama = InputHelper.bacaTeks(scanner, "Nama minuman: ");
        double harga = InputHelper.bacaDouble(scanner, "Harga dasar: ");

        System.out.println("Jenis minuman:");
        System.out.println("1. Coffee");
        System.out.println("2. Non-coffee");
        int jenis = InputHelper.bacaInt(scanner, "Pilih: ", 1, 2);

        Ukuran ukuran = InputHelper.bacaEnum(scanner, "Ukuran default:", Ukuran.values());
        Penyajian penyajian = InputHelper.bacaEnum(scanner,
                "Jenis penyajian default:", Penyajian.values());

        if (jenis == 1) {
            TingkatGula gula = InputHelper.bacaEnum(scanner,
                    "Tingkat gula default:", TingkatGula.values());
            return new MinumanCoffee(nama, harga, ukuran, penyajian, gula);
        }

        boolean soda = InputHelper.bacaYaTidak(scanner, "Bersoda?");
        return new MinumanNonCoffee(nama, harga, ukuran, penyajian, soda);
    }

    /**
     * @return 1 = makanan, 2 = minuman, 0 = batal
     */
    private int pilihJenisMenu() {
        System.out.println("Jenis menu:");
        System.out.println("1. Makanan");
        System.out.println("2. Minuman");
        System.out.println("0. Batal");
        return InputHelper.bacaInt(scanner, "Pilih: ", 0, 2);
    }

    private void tampilkanNamaMakanan() {
        System.out.println("--- Daftar Nama Makanan ---");
        List<Makanan> daftar = menuService.getDaftarMakanan();
        if (daftar.isEmpty()) {
            System.out.println("(belum ada makanan)");
            return;
        }
        for (int i = 0; i < daftar.size(); i++) {
            System.out.println((i + 1) + ". " + daftar.get(i).getNamaMenu());
        }
    }

    private void tampilkanNamaMinuman() {
        System.out.println("--- Daftar Nama Minuman ---");
        List<Minuman> daftar = menuService.getDaftarMinuman();
        if (daftar.isEmpty()) {
            System.out.println("(belum ada minuman)");
            return;
        }
        for (int i = 0; i < daftar.size(); i++) {
            System.out.println((i + 1) + ". " + daftar.get(i).getNamaMenu());
        }
    }

    private void tampilkanNamaSemuaMenu() {
        System.out.println("=== DAFTAR MENU COFFEE SHOP ===");
        tampilkanNamaMakanan();
        System.out.println();
        tampilkanNamaMinuman();
    }

    private void tampilkanDetailSemuaMenu() {
        System.out.println("=== DAFTAR MENU COFFEE SHOP ===");
        System.out.println("--- Daftar Makanan ---");
        List<Makanan> daftarMakanan = menuService.getDaftarMakanan();
        if (daftarMakanan.isEmpty()) {
            System.out.println("(belum ada makanan)");
        } else {
            for (Makanan makanan : daftarMakanan) {
                System.out.println("- " + makanan.getKeterangan());
            }
        }

        System.out.println();
        System.out.println("--- Daftar Minuman ---");
        List<Minuman> daftarMinuman = menuService.getDaftarMinuman();
        if (daftarMinuman.isEmpty()) {
            System.out.println("(belum ada minuman)");
        } else {
            for (Minuman minuman : daftarMinuman) {
                System.out.println("- " + minuman.getKeterangan());
            }
        }
    }

    private void cetakPesanan(Pesanan pesanan) {
        System.out.println("=== Pesanan " + pesanan.getKodePesanan()
                + " | Pemesan: " + pesanan.getNamaPemesan() + " ===");
        List<ItemPesanan> daftarItem = pesanan.getDaftarItem();
        if (daftarItem.isEmpty()) {
            System.out.println("(belum ada item)");
            return;
        }

        for (ItemPesanan item : daftarItem) {
            System.out.println("- " + item.getMenu().getNamaMenu()
                    + " x" + item.getJumlah() + " = " + formatRupiah(item.getSubtotal()));
            System.out.println("  " + item.getMenu().getKeterangan());
        }
        System.out.println("Subtotal: " + formatRupiah(pesanan.getSubtotal()));
        System.out.println("Diskon  : " + formatRupiah(pesanan.getNilaiDiskon())
                + " (" + pesanan.getDiskon().getNama() + ")");
        System.out.println("Pajak   : " + formatRupiah(pesanan.getPajak()));
        System.out.println("Total   : " + formatRupiah(pesanan.getTotal()));
    }

    private String formatRupiah(double nilai) {
        NumberFormat format = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));
        return format.format(nilai);
    }
}
