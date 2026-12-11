package coffeeshopmenu;

/**
 * Minuman berbasis coffee dengan atribut tingkat gula.
 */
public class MinumanCoffee extends Minuman {
    private TingkatGula gula;

    /**
     * @param nama            nama minuman
     * @param harga           harga dasar
     * @param ukuran          ukuran default
     * @param jenisPenyajian  penyajian default
     * @param gula            tingkat gula default
     */
    public MinumanCoffee(String nama, double harga, Ukuran ukuran, Penyajian jenisPenyajian,
                         TingkatGula gula) {
        super(nama, harga, ukuran, jenisPenyajian);
        this.gula = gula;
    }

    public TingkatGula getGula() {
        return gula;
    }

    public void setGula(TingkatGula gula) {
        this.gula = gula;
    }

    @Override
    public MinumanCoffee salin() {
        return new MinumanCoffee(getNamaMenu(), getHarga(), getUkuran(), getJenisPenyajian(), gula);
    }

    @Override
    public double hitungHarga() {
        return super.hitungHarga() + gula.getBiayaTambahan();
    }

    @Override
    public String getKeterangan() {
        return super.getKeterangan() + " | Gula: " + gula;
    }
}
