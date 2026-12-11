package coffeeshopmenu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Implementasi {@link MenuRepository} berbasis {@link Map}.
 *
 * Setiap jenis menu disimpan pada map yang mempertahankan urutan input
 * ({@link LinkedHashMap}) dengan nama menu sebagai key. Dengan demikian
 * pencarian berdasarkan nama dapat dilakukan secara langsung.
 */
public class KatalogMenu implements MenuRepository {
    private final Map<String, Makanan> daftarMakanan;
    private final Map<String, Minuman> daftarMinuman;

    public KatalogMenu() {
        this.daftarMakanan = new LinkedHashMap<>();
        this.daftarMinuman = new LinkedHashMap<>();
    }

    // ================== TAMBAH ==================

    @Override
    public void tambahMakanan(Makanan makanan) {
        daftarMakanan.put(makanan.getNamaMenu(), makanan);
    }

    @Override
    public void tambahMinuman(Minuman minuman) {
        daftarMinuman.put(minuman.getNamaMenu(), minuman);
    }

    // ================== CARI ==================

    @Override
    public Makanan cariMakanan(String nama) {
        Makanan hasil = cariDenganNama(daftarMakanan, nama);
        if (hasil == null) {
            throw new MenuTidakDitemukanException("Makanan '" + nama + "' tidak ditemukan.");
        }
        return hasil;
    }

    @Override
    public Minuman cariMinuman(String nama) {
        Minuman hasil = cariDenganNama(daftarMinuman, nama);
        if (hasil == null) {
            throw new MenuTidakDitemukanException("Minuman '" + nama + "' tidak ditemukan.");
        }
        return hasil;
    }

    /**
     * Mencari nilai map berdasarkan nama. Pencarian pertama dilakukan persis,
     * lalu diulang tanpa membedakan huruf besar/kecil.
     */
    private <T> T cariDenganNama(Map<String, T> map, String nama) {
        T hasil = map.get(nama);
        if (hasil != null) {
            return hasil;
        }
        for (Map.Entry<String, T> entry : map.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(nama)) {
                return entry.getValue();
            }
        }
        return null;
    }

    // ================== UBAH ==================

    @Override
    public void ubahMakanan(String namaLama, Makanan makananBaru) {
        Makanan lama = cariMakanan(namaLama);
        daftarMakanan.remove(lama.getNamaMenu());
        daftarMakanan.put(makananBaru.getNamaMenu(), makananBaru);
    }

    @Override
    public void ubahMinuman(String namaLama, Minuman minumanBaru) {
        Minuman lama = cariMinuman(namaLama);
        daftarMinuman.remove(lama.getNamaMenu());
        daftarMinuman.put(minumanBaru.getNamaMenu(), minumanBaru);
    }

    // ================== HAPUS ==================

    @Override
    public void hapusMakanan(String nama) {
        Makanan makanan = cariMakanan(nama);
        daftarMakanan.remove(makanan.getNamaMenu());
    }

    @Override
    public void hapusMinuman(String nama) {
        Minuman minuman = cariMinuman(nama);
        daftarMinuman.remove(minuman.getNamaMenu());
    }

    // ================== GETTER ==================

    @Override
    public List<Makanan> getDaftarMakanan() {
        return Collections.unmodifiableList(new ArrayList<>(daftarMakanan.values()));
    }

    @Override
    public List<Minuman> getDaftarMinuman() {
        return Collections.unmodifiableList(new ArrayList<>(daftarMinuman.values()));
    }

    @Override
    public List<Menu> getSemuaMenu() {
        List<Menu> semua = new ArrayList<>();
        semua.addAll(daftarMakanan.values());
        semua.addAll(daftarMinuman.values());
        return Collections.unmodifiableList(semua);
    }

    @Override
    public boolean isKosong() {
        return daftarMakanan.isEmpty() && daftarMinuman.isEmpty();
    }

    @Override
    public int getJumlahMakanan() {
        return daftarMakanan.size();
    }

    @Override
    public int getJumlahMinuman() {
        return daftarMinuman.size();
    }
}
