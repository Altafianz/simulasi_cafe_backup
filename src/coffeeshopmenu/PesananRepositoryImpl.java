package coffeeshopmenu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Implementasi {@link PesananRepository} berbasis {@link ArrayList}.
 */
public class PesananRepositoryImpl implements PesananRepository {
    private final List<Pesanan> daftarPesanan = new ArrayList<>();

    @Override
    public void simpan(Pesanan pesanan) {
        daftarPesanan.add(pesanan);
    }

    @Override
    public List<Pesanan> getSemuaPesanan() {
        return Collections.unmodifiableList(new ArrayList<>(daftarPesanan));
    }

    @Override
    public List<Pesanan> cariByNamaPemesan(String namaPemesan) {
        List<Pesanan> hasil = new ArrayList<>();
        for (Pesanan pesanan : daftarPesanan) {
            if (pesanan.getNamaPemesan().equalsIgnoreCase(namaPemesan)) {
                hasil.add(pesanan);
            }
        }
        return Collections.unmodifiableList(hasil);
    }

    @Override
    public int jumlahPesanan() {
        return daftarPesanan.size();
    }
}
