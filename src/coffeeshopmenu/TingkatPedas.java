package coffeeshopmenu;

/**
 * Tingkat pedas makanan berat beserta biaya tambahan.
 */
public enum TingkatPedas {
    TIDAK("Tidak pedas", 0),
    SEDANG("Sedang", 1000),
    PEDAS("Pedas", 2000);

    private final String label;
    private final double biayaTambahan;

    TingkatPedas(String label, double biayaTambahan) {
        this.label = label;
        this.biayaTambahan = biayaTambahan;
    }

    /**
     * @return biaya tambahan untuk tingkat pedas ini
     */
    public double getBiayaTambahan() {
        return biayaTambahan;
    }

    @Override
    public String toString() {
        return label;
    }
}
