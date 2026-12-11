package coffeeshopmenu;

/**
 * Porsi makanan beserta biaya tambahan terhadap harga dasar menu.
 */
public enum Porsi {
    KECIL("Kecil", 0),
    SEDANG("Sedang", 3000),
    BESAR("Besar", 6000);

    private final String label;
    private final double biayaTambahan;

    Porsi(String label, double biayaTambahan) {
        this.label = label;
        this.biayaTambahan = biayaTambahan;
    }

    /**
     * @return biaya tambahan untuk porsi ini
     */
    public double getBiayaTambahan() {
        return biayaTambahan;
    }

    @Override
    public String toString() {
        return label;
    }
}
