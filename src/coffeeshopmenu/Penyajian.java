package coffeeshopmenu;

/**
 * Jenis penyajian minuman beserta biaya tambahan.
 */
public enum Penyajian {
    PANAS("Panas", 0),
    DINGIN("Dingin", 2000);

    private final String label;
    private final double biayaTambahan;

    Penyajian(String label, double biayaTambahan) {
        this.label = label;
        this.biayaTambahan = biayaTambahan;
    }

    /**
     * @return biaya tambahan untuk jenis penyajian ini
     */
    public double getBiayaTambahan() {
        return biayaTambahan;
    }

    @Override
    public String toString() {
        return label;
    }
}
