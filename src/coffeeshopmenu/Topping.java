package coffeeshopmenu;

/**
 * Pilihan topping untuk makanan ringan beserta biaya tambahan.
 */
public enum Topping {
    TANPA_TOPPING("Tanpa topping", 0),
    KACANG("Kacang", 2000),
    COKELAT("Cokelat", 2500),
    KEJU("Keju", 3000),
    OREO("Oreo", 3500),
    COKELAT_KEJU("Cokelat keju", 5000);

    private final String label;
    private final double biayaTambahan;

    Topping(String label, double biayaTambahan) {
        this.label = label;
        this.biayaTambahan = biayaTambahan;
    }

    /**
     * @return biaya tambahan untuk topping ini
     */
    public double getBiayaTambahan() {
        return biayaTambahan;
    }

    @Override
    public String toString() {
        return label;
    }
}
