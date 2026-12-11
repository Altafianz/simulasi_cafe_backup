package coffeeshopmenu;

/**
 * Induk semua exception bisnis pada aplikasi coffee shop.
 * Exception ini ditangkap oleh lapisan UI agar pesan kesalahan
 * tidak ditulis langsung dari class domain.
 */
public class CoffeShopException extends RuntimeException {

    public CoffeShopException(String message) {
        super(message);
    }
}
