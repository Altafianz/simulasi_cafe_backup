package coffeeshopmenu;

/**
 * Kontrak untuk semua jenis diskon pada pesanan.
 */
public interface Diskon {
    /**
     * @param subtotal subtotal pesanan sebelum diskon
     * @return nominal potongan harga
     */
    double hitungDiskon(double subtotal);

    /**
     * @return nama diskon untuk ditampilkan di UI
     */
    String getNama();
}
