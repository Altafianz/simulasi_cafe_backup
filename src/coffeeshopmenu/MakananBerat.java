package coffeeshopmenu;

/**
 * Makanan berat dengan atribut tingkat pedas dan jenis lauk.
 */
public class MakananBerat extends Makanan {
    private TingkatPedas tingkatPedas;
    private JenisLauk jenisLauk;

    /**
     * @param namaMenu     nama makanan
     * @param harga        harga dasar
     * @param kategoriRasa kategori rasa tetap menu
     * @param porsi        porsi default
     * @param tingkatPedas tingkat pedas default
     * @param jenisLauk    lauk default
     */
    public MakananBerat(String namaMenu, double harga, String kategoriRasa, Porsi porsi,
                        TingkatPedas tingkatPedas, JenisLauk jenisLauk) {
        super(namaMenu, harga, kategoriRasa, porsi);
        this.tingkatPedas = tingkatPedas;
        this.jenisLauk = jenisLauk;
    }

    public TingkatPedas getTingkatPedas() {
        return tingkatPedas;
    }

    public JenisLauk getJenisLauk() {
        return jenisLauk;
    }

    public void setTingkatPedas(TingkatPedas tingkatPedas) {
        this.tingkatPedas = tingkatPedas;
    }

    public void setJenisLauk(JenisLauk jenisLauk) {
        this.jenisLauk = jenisLauk;
    }

    @Override
    public MakananBerat salin() {
        return new MakananBerat(getNamaMenu(), getHarga(), getKategoriRasa(), getPorsi(),
                tingkatPedas, jenisLauk);
    }

    @Override
    public double hitungHarga() {
        return super.hitungHarga()
                + tingkatPedas.getBiayaTambahan()
                + jenisLauk.getBiayaTambahan();
    }

    @Override
    public String getKeterangan() {
        return super.getKeterangan() + " | Pedas: " + tingkatPedas + " | Lauk: " + jenisLauk;
    }
}
