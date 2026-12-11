package coffeeshopmenu;

import java.util.List;

/**
 * Kontrak penyimpanan katalog menu. Implementasi dapat berupa ArrayList,
 * Map, atau sumber data lain tanpa mengubah service dan UI.
 */
public interface MenuRepository {

    void tambahMakanan(Makanan makanan);

    void tambahMinuman(Minuman minuman);

    /**
     * @throws MenuTidakDitemukanException jika nama tidak ada
     */
    Makanan cariMakanan(String nama);

    /**
     * @throws MenuTidakDitemukanException jika nama tidak ada
     */
    Minuman cariMinuman(String nama);

    void ubahMakanan(String namaLama, Makanan makananBaru);

    void ubahMinuman(String namaLama, Minuman minumanBaru);

    void hapusMakanan(String nama);

    void hapusMinuman(String nama);

    List<Makanan> getDaftarMakanan();

    List<Minuman> getDaftarMinuman();

    List<Menu> getSemuaMenu();

    boolean isKosong();

    int getJumlahMakanan();

    int getJumlahMinuman();
}
