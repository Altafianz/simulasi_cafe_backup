package coffeeshopmenu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Lapisan service untuk pembuatan, pengisian, dan penyimpanan pesanan.
 *
 * Daftar pilihan diskon disimpan di service (bukan di UI) agar UI console dan
 * GUI dapat memakai sumber pilihan yang sama.
 */
public class PesananService {
    private final PesananRepository pesananRepository;
    private final List<Diskon> pilihanDiskon;

    /**
     * @param pesananRepository implementasi penyimpanan pesanan
     */
    public PesananService(PesananRepository pesananRepository) {
        this.pesananRepository = pesananRepository;
        List<Diskon> diskon = new ArrayList<>();
        diskon.add(new TanpaDiskon());
        diskon.add(new DiskonPersen(10));
        diskon.add(new DiskonNominal(5000));
        this.pilihanDiskon = Collections.unmodifiableList(diskon);
    }

    /**
     * Membuat pesanan baru dengan kode dari satu-satunya generator kode.
     *
     * @param namaPemesan nama konsumen
     * @return pesanan kosong yang siap diisi
     */
    public Pesanan buatPesanan(String namaPemesan) {
        return new Pesanan(KodePesananGenerator.berikutnya(), namaPemesan);
    }

    /**
     * Menambahkan item ke pesanan. Menu akan disalin oleh {@link Pesanan}.
     *
     * @throws MenuTidakDitemukanException jika menu {@code null}
     * @throws JumlahTidakValidException   jika jumlah tidak valid
     */
    public void tambahItem(Pesanan pesanan, Menu menu, int jumlah) {
        pesanan.addItem(menu, jumlah);
    }

    /**
     * @return daftar diskon yang tersedia, tidak dapat diubah dari luar
     */
    public List<Diskon> getPilihanDiskon() {
        return pilihanDiskon;
    }

    public void terapkanDiskon(Pesanan pesanan, Diskon diskon) {
        pesanan.setDiskon(diskon);
    }

    public void simpan(Pesanan pesanan) {
        pesananRepository.simpan(pesanan);
    }

    public List<Pesanan> getSemuaPesanan() {
        return pesananRepository.getSemuaPesanan();
    }

    public List<Pesanan> getPesananByNama(String namaPemesan) {
        return pesananRepository.cariByNamaPemesan(namaPemesan);
    }

    public int getJumlahPesanan() {
        return pesananRepository.jumlahPesanan();
    }

    /**
     * @return total pendapatan dari semua pesanan yang tersimpan
     */
    public double getTotalPendapatan() {
        double total = 0;
        for (Pesanan pesanan : pesananRepository.getSemuaPesanan()) {
            total += pesanan.getTotal();
        }
        return total;
    }
}
