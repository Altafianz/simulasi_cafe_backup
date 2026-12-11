package coffeeshopmenu;

/**
 * Dilempar ketika jumlah item pesanan tidak lebih dari nol.
 */
public class JumlahTidakValidException extends CoffeShopException {

    public JumlahTidakValidException(String message) {
        super(message);
    }
}
