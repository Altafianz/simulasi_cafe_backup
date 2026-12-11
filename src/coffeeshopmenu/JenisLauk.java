package coffeeshopmenu;

/**
 * Pilihan lauk untuk makanan berat beserta biaya tambahan.
 */
public enum JenisLauk {
    TELUR("Telur", 2000),
    TAHU_TEMPE("Tahu & tempe", 2500),
    BAKSO_SOSIS("Bakso & sosis", 4000),
    AYAM("Ayam", 5000),
    IKAN("Ikan", 6000),
    DAGING("Daging", 8000);

    private final String label;
    private final double biayaTambahan;

    JenisLauk(String label, double biayaTambahan) {
        this.label = label;
        this.biayaTambahan = biayaTambahan;
    }

    /**
     * @return biaya tambahan untuk jenis lauk ini
     */
    public double getBiayaTambahan() {
        return biayaTambahan;
    }

    @Override
    public String toString() {
        return label;
    }
}
