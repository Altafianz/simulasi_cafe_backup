package coffeeshopmenu;

/**
 * Dilempar ketika harga menu bernilai negatif.
 */
public class HargaTidakValidException extends CoffeShopException {

    public HargaTidakValidException(String message) {
        super(message);
    }
}
