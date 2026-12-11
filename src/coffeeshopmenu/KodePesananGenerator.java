package coffeeshopmenu;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Satu-satunya sumber penomoran kode pesanan.
 *
 * Kode dibuat berurutan, misalnya P001, P002, dan seterusnya. Dengan
 * memusatkan penghitung di sini, tidak ada lagi penghitung ganda di class
 * {@link Pesanan}.
 */
public final class KodePesananGenerator {
    private static final AtomicInteger NOMOR = new AtomicInteger(0);

    private KodePesananGenerator() {
    }

    /**
     * @return kode pesanan berikutnya
     */
    public static String berikutnya() {
        return String.format("P%03d", NOMOR.incrementAndGet());
    }
}
