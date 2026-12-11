package coffeeshopmenu;

/**
 * Menu makanan. Kategori rasa merupakan atribut tetap menu, sedangkan
 * porsi dipilih konsumen saat memesan.
 */
public abstract class Makanan extends Menu {
    private String kategoriRasa;
    private Porsi porsi;

    /**
     * @param namaMenu     nama makanan
     * @param harga        harga dasar
     * @param kategoriRasa kategori rasa tetap menu
     * @param porsi        porsi default
     */
    public Makanan(String namaMenu, double harga, String kategoriRasa, Porsi porsi) {
        super(namaMenu, harga);
        this.kategoriRasa = kategoriRasa;
        this.porsi = porsi;
    }

    public String getKategoriRasa() {
        return kategoriRasa;
    }

    public Porsi getPorsi() {
        return porsi;
    }

    public void setKategoriRasa(String kategoriRasa) {
        this.kategoriRasa = kategoriRasa;
    }

    public void setPorsi(Porsi porsi) {
        this.porsi = porsi;
    }

    /**
     * @return salinan makanan dengan tipe konkret yang sama
     */
    @Override
    public abstract Makanan salin();

    @Override
    public double hitungHarga() {
        return getHarga() + porsi.getBiayaTambahan();
    }

    @Override
    public String getKeterangan() {
        return getNamaMenu() + " | Harga: " + formatHarga(hitungHarga())
                + " | Rasa: " + kategoriRasa + " | Porsi: " + porsi;
    }
}
