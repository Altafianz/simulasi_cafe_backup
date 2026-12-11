package coffeeshopmenu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Pesanan milik seorang konsumen yang berisi daftar item dan diskon.
 * Class ini tidak melakukan input maupun output; semua validasi dilempar
 * sebagai custom exception untuk ditangani lapisan UI.
 */
public class Pesanan {
    /** Tarif pajak yang dikenakan setelah diskon. */
    public static final double PAJAK = 0.10;

    private final String kodePesanan;
    private final String namaPemesan;
    private final List<ItemPesanan> daftarItem;
    private Diskon diskon = new TanpaDiskon();

    /**
     * @param kodePesanan kode unik pesanan, misalnya P001
     * @param namaPemesan nama konsumen
     */
    public Pesanan(String kodePesanan, String namaPemesan) {
        this.kodePesanan = kodePesanan;
        this.namaPemesan = namaPemesan;
        this.daftarItem = new ArrayList<>();
    }

    public String getKodePesanan() {
        return kodePesanan;
    }

    public String getNamaPemesan() {
        return namaPemesan;
    }

    /**
     * @return daftar item yang tidak dapat diubah dari luar
     */
    public List<ItemPesanan> getDaftarItem() {
        return Collections.unmodifiableList(daftarItem);
    }

    public boolean isKosong() {
        return daftarItem.isEmpty();
    }

    /**
     * Menambahkan item ke pesanan. Menu disalin terlebih dahulu agar template
     * di katalog tidak ikut berubah.
     *
     * @param menu   menu yang sudah dikonfigurasi konsumen
     * @param jumlah jumlah item
     * @throws MenuTidakDitemukanException jika menu bernilai {@code null}
     * @throws JumlahTidakValidException   jika jumlah tidak lebih dari nol
     */
    public void addItem(Menu menu, int jumlah) {
        if (menu == null) {
            throw new MenuTidakDitemukanException("Menu tidak valid atau tidak ditemukan.");
        }
        if (jumlah <= 0) {
            throw new JumlahTidakValidException("Jumlah harus lebih dari 0.");
        }
        daftarItem.add(new ItemPesanan(menu.salin(), jumlah));
    }

    public double getSubtotal() {
        double subtotal = 0;
        for (ItemPesanan item : daftarItem) {
            subtotal += item.getSubtotal();
        }
        return subtotal;
    }

    public void setDiskon(Diskon diskon) {
        this.diskon = (diskon == null) ? new TanpaDiskon() : diskon;
    }

    public Diskon getDiskon() {
        return diskon;
    }

    public double getNilaiDiskon() {
        return diskon.hitungDiskon(getSubtotal());
    }

    public double getPajak() {
        return (getSubtotal() - getNilaiDiskon()) * PAJAK;
    }

    public double getTotal() {
        return getSubtotal() - getNilaiDiskon() + getPajak();
    }
}
