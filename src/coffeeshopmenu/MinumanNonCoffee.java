package coffeeshopmenu;

/**
 * Minuman non-coffee. Status soda merupakan atribut tetap menu.
 */
public class MinumanNonCoffee extends Minuman {
    private boolean isSoda;

    /**
     * @param nama            nama minuman
     * @param harga           harga dasar
     * @param ukuran          ukuran default
     * @param jenisPenyajian  penyajian default
     * @param isSoda          {@code true} jika minuman bersoda
     */
    public MinumanNonCoffee(String nama, double harga, Ukuran ukuran, Penyajian jenisPenyajian,
                            boolean isSoda) {
        super(nama, harga, ukuran, jenisPenyajian);
        this.isSoda = isSoda;
    }

    public boolean isSoda() {
        return isSoda;
    }

    public void setSoda(boolean isSoda) {
        this.isSoda = isSoda;
    }

    @Override
    public MinumanNonCoffee salin() {
        return new MinumanNonCoffee(getNamaMenu(), getHarga(), getUkuran(), getJenisPenyajian(),
                isSoda);
    }

    @Override
    public double hitungHarga() {
        return super.hitungHarga();
    }

    @Override
    public String getKeterangan() {
        return super.getKeterangan() + " | Soda: " + (isSoda ? "ya" : "tidak");
    }
}
