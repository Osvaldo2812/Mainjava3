import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {
            Menu menu = new Menu();
            Pesanan pesanan = new Pesanan();
            
            int pilihan;
            
            do {
                System.out.println("\n========= MENU UTAMA =========");
                System.out.println("1. Tambah Makanan");
                System.out.println("2. Tambah Minuman");
                System.out.println("3. Tambah Diskon");
                System.out.println("4. Tampilkan Menu");
                System.out.println("5. Simpan Menu ke File");
                System.out.println("6. Muat Menu dari File");
                System.out.println("7. Buat Pesanan");
                System.out.println("8. Cetak Struk");
                System.out.println("9. Simpan Struk ke File");
                System.out.println("0. Keluar");
                System.out.print("Pilih menu: ");
                pilihan = input.nextInt();
                input.nextLine();
                
                switch (pilihan) {
                    case 1 -> {
                        System.out.print("Nama Makanan: ");
                        String namaM = input.nextLine();
                        System.out.print("Harga: ");
                        double hargaM = input.nextDouble();
                        input.nextLine();
                        System.out.print("Jenis Makanan: ");
                        String jenisM = input.nextLine();
                        
                        menu.tambahItem(new Makanan(namaM, hargaM, jenisM));
                        System.out.println(">> Makanan ditambahkan!");
                    }
                        
                    case 2 -> {
                        System.out.print("Nama Minuman: ");
                        String namaMin = input.nextLine();
                        System.out.print("Harga: ");
                        double hargaMin = input.nextDouble();
                        input.nextLine();
                        System.out.print("Jenis Minuman: ");
                        String jenisMin = input.nextLine();
                        
                        menu.tambahItem(new Minuman(namaMin, hargaMin, jenisMin));
                        System.out.println(">> Minuman ditambahkan!");
                    }
                        
                    case 3 -> {
                        System.out.print("Nama Diskon: ");
                        String namaD = input.nextLine();
                        System.out.print("Persentase Diskon (%): ");
                        double persen = input.nextDouble();
                        
                        menu.tambahItem(new Diskon(namaD, persen));
                        System.out.println(">> Diskon ditambahkan!");
                    }
                        
                    case 4 -> menu.tampilkanMenu();
                        
                    case 5 -> menu.saveToFile("menu.txt");
                        
                    case 6 -> menu.loadFromFile("menu.txt");
                        
                    case 7 -> {
                        if (menu.size() == 0) {
                            System.out.println("Menu kosong! Tambahkan menu dulu.");
                            break;
                        }
                        
                        menu.tampilkanMenu();
                        System.out.print("Pilih nomor menu: ");
                        int no = input.nextInt() - 1;
                        
                        System.out.print("Jumlah: ");
                        int jumlah = input.nextInt();
                        
                        try {
                            pesanan.tambahPesanan(menu.getItem(no), jumlah);
                            System.out.println(">> Item ditambahkan ke pesanan");
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                    }
                        
                    case 8 -> System.out.println(pesanan.generateStruk());
                        
                    case 9 -> pesanan.saveStrukToFile("struk.txt");
                        
                    case 0 -> System.out.println("Terima kasih telah menggunakan aplikasi!");
                        
                    default -> System.out.println("Pilihan tidak valid!");
                }
                
            } while (pilihan != 0);
        }
    }
}
