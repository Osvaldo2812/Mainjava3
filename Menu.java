import java.io.*;
import java.util.ArrayList;

public class Menu {

    private ArrayList<MenuItem> daftarMenu = new ArrayList<>();

    // Menambahkan item ke daftar menu
    public void tambahItem(MenuItem item) {
        daftarMenu.add(item);
    }

    // Menampilkan seluruh menu
    public void tampilkanMenu() {
        System.out.println("\n======= DAFTAR MENU RESTORAN =======");
        for (int i = 0; i < daftarMenu.size(); i++) {
            System.out.print((i + 1) + ". ");
            daftarMenu.get(i).tampilMenu();
        }
        System.out.println("====================================\n");
    }

    // Mendapatkan item berdasarkan nomor index
    public MenuItem getItem(int index) {
        if (index < 0 || index >= daftarMenu.size()) {
            throw new IndexOutOfBoundsException("Menu tidak ditemukan!");
        }
        return daftarMenu.get(index);
    }

    // ============================
    //  SAVE MENU KE FILE
    // ============================
    public void saveToFile(String filename) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {

            for (MenuItem item : daftarMenu) {
                switch (item) {
                    case Makanan makanan -> bw.write(makanan.toFileString());
                    case Minuman minuman -> bw.write(minuman.toFileString());
                    case Diskon diskon -> bw.write(diskon.toFileString());
                    default -> {
                    }
                }
                bw.newLine();
            }

            System.out.println(">> Menu berhasil disimpan ke file: " + filename);

        } catch (IOException e) {
            System.out.println("Gagal menyimpan file: " + e.getMessage());
        }
    }

    // ============================
    //  LOAD MENU DARI FILE
    // ============================
    public void loadFromFile(String filename) {
        daftarMenu.clear(); // kosongkan menu dulu

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {

            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(";");

                switch (data[0]) {
                    case "MAKANAN" -> daftarMenu.add(
                                new Makanan(data[1], Double.parseDouble(data[2]), data[3])
                        );

                    case "MINUMAN" -> daftarMenu.add(
                                new Minuman(data[1], Double.parseDouble(data[2]), data[3])
                        );

                    case "DISKON" -> daftarMenu.add(
                                new Diskon(data[1], Double.parseDouble(data[2]))
                        );
                }
            }

            System.out.println(">> Menu berhasil dimuat dari file: " + filename);

        } catch (IOException e) {
            System.out.println("Gagal memuat file: " + e.getMessage());
        }
    }

    // Mendapatkan jumlah item dalam menu
    public int size() {
        return daftarMenu.size();
    }

    public ArrayList<MenuItem> getDaftarMenu() {
        return daftarMenu;
    }

    public void setDaftarMenu(ArrayList<MenuItem> daftarMenu) {
        this.daftarMenu = daftarMenu;
    }
}
