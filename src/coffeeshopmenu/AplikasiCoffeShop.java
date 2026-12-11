package coffeeshopmenu;

import java.util.Scanner;

/**
 * Titik rakit aplikasi coffee shop.
 *
 * Class ini membuat implementasi repository, menyuntikkannya ke service,
 * mengisi data awal, lalu menjalankan lapisan UI console. Logika bisnis tidak
 * berada di sini sehingga UI lain (misalnya GUI) dapat memakai service yang sama.
 */
public class AplikasiCoffeShop {
    private final Scanner scanner;
    private final MenuService menuService;
    private final PesananService pesananService;

    public AplikasiCoffeShop() {
        MenuRepository menuRepository = new KatalogMenu();
        PesananRepository pesananRepository = new PesananRepositoryImpl();

        this.menuService = new MenuService(menuRepository);
        this.pesananService = new PesananService(pesananRepository);
        this.scanner = new Scanner(System.in);

        dataAwal();
    }

    /**
     * Mengisi katalog dengan contoh menu awal.
     */
    private void dataAwal() {
        menuService.tambahMakanan(new MakananBerat(
                "Nasi Goreng Spesial", 28000, "Gurih", Porsi.SEDANG,
                TingkatPedas.SEDANG, JenisLauk.AYAM));
        menuService.tambahMakanan(new MakananRingan(
                "Roti Bakar", 18000, "Manis", Porsi.KECIL, Topping.COKELAT_KEJU));
        menuService.tambahMakanan(new MakananBerat(
                "Mie Nyemek", 20000, "Pedas", Porsi.SEDANG,
                TingkatPedas.PEDAS, JenisLauk.BAKSO_SOSIS));

        menuService.tambahMinuman(new MinumanCoffee(
                "Caffe Latte", 25000, Ukuran.S, Penyajian.PANAS, TingkatGula.NORMAL));
        menuService.tambahMinuman(new MinumanNonCoffee(
                "Lemon Soda", 20000, Ukuran.L, Penyajian.DINGIN, true));
    }

    /**
     * Menjalankan aplikasi console.
     */
    public void jalankan() {
        try {
            ConsoleUI ui = new ConsoleUI(menuService, pesananService, scanner);
            ui.jalankan();
        } finally {
            scanner.close();
        }
    }
}
