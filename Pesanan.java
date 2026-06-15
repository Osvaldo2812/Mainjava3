import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Pesanan {

    // Menyimpan item + jumlahnya
    private static class PesananItem {
        MenuItem item;
        int jumlah;

        PesananItem(MenuItem item, int jumlah) {
            this.item = item;
            this.jumlah = jumlah;
        }
    }

    @SuppressWarnings("FieldMayBeFinal")
    private ArrayList<PesananItem> daftarPesanan = new ArrayList<>();
    private double totalDiskon = 0;

    // Menambah item ke pesanan
    public void tambahPesanan(MenuItem item, int jumlah) {
        daftarPesanan.add(new PesananItem(item, jumlah));

        // Jika item adalah diskon → simpan nilai diskonnya
        if (item instanceof Diskon diskon) {
            totalDiskon = diskon.getPersenDiskon();
        }
    }

    // Hitung total sebelum diskon
    public double getTotalSebelumDiskon() {
        double total = 0;

        for (PesananItem pi : daftarPesanan) {
            if (!(pi.item instanceof Diskon)) {
                total += pi.item.getHarga() * pi.jumlah;
            }
        }
        return total;
    }

    // Hitung total setelah diskon
    public double getTotalSetelahDiskon() {
        double total = getTotalSebelumDiskon();
        return total - (total * totalDiskon / 100.0);
    }

    // ================================
    //        CETAK STRUK RAPIH
    // ================================
    public String generateStruk() {
        StringBuilder sb = new StringBuilder();

        sb.append("\n====================================\n");
        sb.append("            STRUK PESANAN           \n");
        sb.append("====================================\n");

        for (PesananItem pi : daftarPesanan) {
            if (pi.item instanceof Diskon diskon) {
                sb.append(String.format("Diskon: %-20s %s%%\n",
                        pi.item.getNama(), diskon.getPersenDiskon()));
            } else {
                sb.append(String.format("%-20s x%-2d Rp%.0f\n",
                        pi.item.getNama(), pi.jumlah, pi.item.getHarga() * pi.jumlah));
            }
        }

        sb.append("------------------------------------\n");
        sb.append(String.format("Total Sebelum Diskon : Rp%.0f\n", getTotalSebelumDiskon()));
        sb.append(String.format("Diskon               : %.0f%%\n", totalDiskon));
        sb.append(String.format("Total Akhir          : Rp%.0f\n", getTotalSetelahDiskon()));
        sb.append("====================================\n");

        return sb.toString();
    }

    // =========================================
    //      SIMPAN STRUK KE FILE TXT
    // =========================================
    public void saveStrukToFile(String filename) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {

            bw.write(generateStruk());
            System.out.println(">> Struk berhasil disimpan ke: " + filename);

        } catch (IOException e) {
            System.out.println("Gagal menyimpan struk: " + e.getMessage());
        }
    }
}
