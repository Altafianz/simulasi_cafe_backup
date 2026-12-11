package coffeeshopmenu;

/**
 * Makanan ringan dengan atribut topping.
 */
public class MakananRingan extends Makanan {
    private Topping topping;

    /**
     * @param namaMenu     nama makanan
     * @param harga        harga dasar
     * @param kategoriRasa kategori rasa tetap menu
     * @param porsi        porsi default
     * @param topping      topping default
     */
    public MakananRingan(String namaMenu, double harga, String kategoriRasa, Porsi porsi,
                         Topping topping) {
        super(namaMenu, harga, kategoriRasa, porsi);
        this.topping = topping;
    }

    public Topping getTopping() {
        return topping;
    }

    public void setTopping(Topping topping) {
        this.topping = topping;
    }

    @Override
    public MakananRingan salin() {
        return new MakananRingan(getNamaMenu(), getHarga(), getKategoriRasa(), getPorsi(), topping);
    }

    @Override
    public double hitungHarga() {
        return super.hitungHarga() + topping.getBiayaTambahan();
    }

    @Override
    public String getKeterangan() {
        return super.getKeterangan() + " | Topping: " + topping;
    }
}
