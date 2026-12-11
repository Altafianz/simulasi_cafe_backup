package coffeeshopmenu;

import java.util.List;

/**
 * Kontrak penyimpanan pesanan. Service hanya bergantung pada interface ini
 * sehingga implementasi penyimpanan dapat diganti tanpa mengubah logika bisnis.
 */
public interface PesananRepository {

    void simpan(Pesanan pesanan);

    List<Pesanan> getSemuaPesanan();

    List<Pesanan> cariByNamaPemesan(String namaPemesan);

    int jumlahPesanan();
}
