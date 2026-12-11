package coffeeshopmenu;

/**
 * Diskon berupa persentase dari subtotal.
 */
public class DiskonPersen implements Diskon {
    private final double persen;

    /**
     * @param persen persentase diskon
     * @throws DiskonTidakValidException jika persen di luar 0-100
     */
    public DiskonPersen(double persen) {
        if (persen < 0 || persen > 100) {
            throw new DiskonTidakValidException("Persen diskon harus antara 0 dan 100.");
        }
        this.persen = persen;
    }

    @Override
    public double hitungDiskon(double subtotal) {
        return subtotal * persen / 100;
    }

    @Override
    public String getNama() {
        return "Diskon " + formatAngka(persen) + "%";
    }

    private String formatAngka(double nilai) {
        if (nilai == Math.rint(nilai)) {
            return String.valueOf((long) nilai);
        }
        return String.valueOf(nilai);
    }
}
