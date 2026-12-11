package coffeeshopmenu;

/**
 * Menu minuman. Ukuran dan jenis penyajian dipilih konsumen saat memesan.
 */
public abstract class Minuman extends Menu {
    private Ukuran ukuran;
    private Penyajian jenisPenyajian;

    /**
     * @param namaMenu       nama minuman
     * @param harga          harga dasar
     * @param ukuran         ukuran default
     * @param jenisPenyajian penyajian default
     */
    public Minuman(String namaMenu, double harga, Ukuran ukuran, Penyajian jenisPenyajian) {
        super(namaMenu, harga);
        this.ukuran = ukuran;
        this.jenisPenyajian = jenisPenyajian;
    }

    public Penyajian getJenisPenyajian() {
        return jenisPenyajian;
    }

    public Ukuran getUkuran() {
        return ukuran;
    }

    public void setJenisPenyajian(Penyajian jenisPenyajian) {
        this.jenisPenyajian = jenisPenyajian;
    }

    public void setUkuran(Ukuran ukuran) {
        this.ukuran = ukuran;
    }

    /**
     * @return salinan minuman dengan tipe konkret yang sama
     */
    @Override
    public abstract Minuman salin();

    @Override
    public double hitungHarga() {
        return getHarga()
                + ukuran.getBiayaTambahan()
                + jenisPenyajian.getBiayaTambahan();
    }

    @Override
    public String getKeterangan() {
        return getNamaMenu() + " | Harga: " + formatHarga(hitungHarga())
                + " | Ukuran: " + ukuran + " | Penyajian: " + jenisPenyajian;
    }
}
