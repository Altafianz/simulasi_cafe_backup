package coffeeshopmenu;

import java.util.List;

/**
 * Lapisan service untuk operasi katalog menu.
 *
 * Service ini hanya bergantung pada {@link MenuRepository}, sehingga dapat
 * dipakai oleh UI console maupun GUI tanpa perubahan logika bisnis.
 */
public class MenuService {
    private final MenuRepository menuRepository;

    /**
     * @param menuRepository implementasi penyimpanan menu
     */
    public MenuService(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    public void tambahMakanan(Makanan makanan) {
        menuRepository.tambahMakanan(makanan);
    }

    public void tambahMinuman(Minuman minuman) {
        menuRepository.tambahMinuman(minuman);
    }

    /**
     * @throws MenuTidakDitemukanException jika nama makanan tidak ada
     */
    public Makanan cariMakanan(String nama) {
        return menuRepository.cariMakanan(nama);
    }

    /**
     * @throws MenuTidakDitemukanException jika nama minuman tidak ada
     */
    public Minuman cariMinuman(String nama) {
        return menuRepository.cariMinuman(nama);
    }

    /**
     * @throws MenuTidakDitemukanException jika nama lama tidak ada
     */
    public void ubahMakanan(String namaLama, Makanan makananBaru) {
        menuRepository.ubahMakanan(namaLama, makananBaru);
    }

    /**
     * @throws MenuTidakDitemukanException jika nama lama tidak ada
     */
    public void ubahMinuman(String namaLama, Minuman minumanBaru) {
        menuRepository.ubahMinuman(namaLama, minumanBaru);
    }

    /**
     * @throws MenuTidakDitemukanException jika nama tidak ada
     */
    public void hapusMakanan(String nama) {
        menuRepository.hapusMakanan(nama);
    }

    /**
     * @throws MenuTidakDitemukanException jika nama tidak ada
     */
    public void hapusMinuman(String nama) {
        menuRepository.hapusMinuman(nama);
    }

    public List<Makanan> getDaftarMakanan() {
        return menuRepository.getDaftarMakanan();
    }

    public List<Minuman> getDaftarMinuman() {
        return menuRepository.getDaftarMinuman();
    }

    public List<Menu> getSemuaMenu() {
        return menuRepository.getSemuaMenu();
    }

    public boolean isKosong() {
        return menuRepository.isKosong();
    }

    public int getJumlahMakanan() {
        return menuRepository.getJumlahMakanan();
    }

    public int getJumlahMinuman() {
        return menuRepository.getJumlahMinuman();
    }

    /**
     * Membuat salinan template menu untuk dikonfigurasi konsumen.
     *
     * @param menu template menu
     * @return salinan menu
     */
    public Menu salinMenu(Menu menu) {
        return menu.salin();
    }
}
