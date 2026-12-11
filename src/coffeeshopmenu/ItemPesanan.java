package coffeeshopmenu;

/**
 * Satu baris item di dalam pesanan: salinan menu yang dipesan dan jumlahnya.
 * Relasi HAS-A antara {@link Pesanan} dan {@link Menu}.
 */
public class ItemPesanan {
    private final Menu menu;
    private final int jumlah;

    /**
     * @param menu   salinan menu yang sudah berisi atribut pilihan konsumen
     * @param jumlah banyaknya item yang dipesan
     */
    public ItemPesanan(Menu menu, int jumlah) {
        this.menu = menu;
        this.jumlah = jumlah;
    }

    public Menu getMenu() {
        return menu;
    }

    public int getJumlah() {
        return jumlah;
    }

    /**
     * @return harga satu item setelah biaya atribut dihitung
     */
    public double getHargaSatuan() {
        return menu.hitungHarga();
    }

    /**
     * @return harga satuan dikali jumlah
     */
    public double getSubtotal() {
        return getHargaSatuan() * jumlah;
    }
}
