package coffeeshopmenu;

/**
 * Template dasar sebuah menu coffee shop.
 *
 * Sebuah menu menyimpan nama, harga dasar, dan atribut default. Saat konsumen
 * memesan, menu disalin melalui {@link #salin()} lalu atribut pilihannya diubah
 * melalui setter. Harga akhir dihitung oleh {@link #hitungHarga()}.
 */
public abstract class Menu {
    private String namaMenu;
    private double harga;

    /**
     * @param namaMenu nama menu
     * @param harga    harga dasar menu
     * @throws HargaTidakValidException jika harga negatif
     */
    public Menu(String namaMenu, double harga) {
        this.namaMenu = namaMenu;
        setHarga(harga);
    }

    public String getNamaMenu() {
        return namaMenu;
    }

    public double getHarga() {
        return harga;
    }

    public void setNamaMenu(String namaMenu) {
        this.namaMenu = namaMenu;
    }

    /**
     * Mengubah harga dasar menu.
     *
     * @throws HargaTidakValidException jika harga negatif
     */
    public void setHarga(double hargaMenu) {
        if (hargaMenu < 0) {
            throw new HargaTidakValidException("Harga tidak boleh negatif: " + hargaMenu);
        }
        this.harga = hargaMenu;
    }

    /**
     * Membuat salinan menu dengan tipe konkret dan atribut yang sama.
     * Salinan inilah yang dimodifikasi konsumen saat memesan sehingga
     * template asli di katalog tetap aman.
     *
     * @return salinan menu dengan tipe konkret yang sama
     */
    public abstract Menu salin();

    /**
     * Menghitung harga akhir berdasarkan harga dasar dan atribut yang dipilih.
     *
     * @return harga akhir menu
     */
    public abstract double hitungHarga();

    /**
     * @return ringkasan teks menu untuk ditampilkan oleh lapisan UI
     */
    public abstract String getKeterangan();

    /**
     * Memformat nominal agar tampil rapi tanpa desimal jika nilainya bulat.
     */
    protected String formatHarga(double nilai) {
        if (nilai == Math.rint(nilai)) {
            return String.valueOf((long) nilai);
        }
        return String.valueOf(nilai);
    }
}
