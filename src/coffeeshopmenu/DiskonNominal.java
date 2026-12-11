package coffeeshopmenu;

/**
 * Diskon berupa potongan nominal tetap.
 */
public class DiskonNominal implements Diskon {
    private final double nominal;

    /**
     * @param nominal nominal potongan
     * @throws DiskonTidakValidException jika nominal negatif
     */
    public DiskonNominal(double nominal) {
        if (nominal < 0) {
            throw new DiskonTidakValidException("Nominal diskon tidak boleh negatif.");
        }
        this.nominal = nominal;
    }

    @Override
    public double hitungDiskon(double subtotal) {
        return Math.min(nominal, subtotal);
    }

    @Override
    public String getNama() {
        return "Potongan Rp" + formatAngka(nominal);
    }

    private String formatAngka(double nilai) {
        if (nilai == Math.rint(nilai)) {
            return String.valueOf((long) nilai);
        }
        return String.valueOf(nilai);
    }
}
