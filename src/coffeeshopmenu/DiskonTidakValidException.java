package coffeeshopmenu;

/**
 * Dilempar ketika nilai diskon berada di luar batas yang diperbolehkan.
 */
public class DiskonTidakValidException extends CoffeShopException {

    public DiskonTidakValidException(String message) {
        super(message);
    }
}
