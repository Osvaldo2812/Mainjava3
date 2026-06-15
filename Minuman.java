public class Minuman extends MenuItem {
    private String jenisMinuman;

    public Minuman(String nama, double harga, String jenisMinuman) {
        super(nama, harga, "Minuman");
        this.jenisMinuman = jenisMinuman;
    }

    public String getJenisMinuman() {
        return jenisMinuman;
    }

    public void setJenisMinuman(String jenisMinuman) {
        this.jenisMinuman = jenisMinuman;
    }

    @Override
    public void tampilMenu() {
        System.out.println("[Minuman] " + getNama() + " - Rp" + getHarga() +
                " | Jenis: " + jenisMinuman);
    }

    // Format untuk simpan ke file
    public String toFileString() {
        return "MINUMAN;" + getNama() + ";" + getHarga() + ";" + jenisMinuman;
    }
}
