package coffeeshopmenu;

/**
 * Ukuran minuman beserta biaya tambahan terhadap harga dasar menu.
 */
public enum Ukuran {
    XS("Extra Small", 0),
    S("Small", 2000),
    M("Medium", 4000),
    L("Large", 6000);

    private final String label;
    private final double biayaTambahan;

    Ukuran(String label, double biayaTambahan) {
        this.label = label;
        this.biayaTambahan = biayaTambahan;
    }

    /**
     * @return biaya tambahan untuk ukuran ini
     */
    public double getBiayaTambahan() {
        return biayaTambahan;
    }

    @Override
    public String toString() {
        return label;
    }
}
