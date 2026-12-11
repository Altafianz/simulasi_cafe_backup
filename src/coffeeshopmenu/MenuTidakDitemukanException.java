package coffeeshopmenu;

/**
 * Dilempar ketika menu yang dicari tidak ada di katalog.
 */
public class MenuTidakDitemukanException extends CoffeShopException {

    public MenuTidakDitemukanException(String message) {
        super(message);
    }
}
