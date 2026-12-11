package coffeeshopmenu;

/**
 * Tingkat gula minuman coffee beserta biaya tambahan.
 */
public enum TingkatGula {
    NON("Tanpa gula", 0),
    LESS("Sedikit gula", 0),
    NORMAL("Gula normal", 0);

    private final String label;
    private final double biayaTambahan;

    TingkatGula(String label, double biayaTambahan) {
        this.label = label;
        this.biayaTambahan = biayaTambahan;
    }

    /**
     * @return biaya tambahan untuk tingkat gula ini
     */
    public double getBiayaTambahan() {
        return biayaTambahan;
    }

    @Override
    public String toString() {
        return label;
    }
}
