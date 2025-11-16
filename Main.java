import java.util.ArrayList;
import java.util.Scanner;

class Menu {
    String nama;
    double harga;
    String kategori; // "Makanan" atau "Minuman"

    Menu(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    void tampilkanMenu(int index) {
        System.out.printf("%d. %-20s Rp. %.0f\n", index, nama, harga);
    }
}

public class Main {
    static ArrayList<Menu> daftarMenu = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // Inisialisasi menu awal
        tambahMenuAwal();

        boolean jalan = true;
        while (jalan) {
            System.out.println("\n=== APLIKASI RESTORAN ===");
            System.out.println("1. Menu Pelanggan");
            System.out.println("2. Manajemen Menu (Admin)");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            int pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    menuPelanggan();
                    break;
                case 2:
                    menuAdmin();
                    break;
                case 3:
                    jalan = false;
                    System.out.println("Terima kasih telah menggunakan aplikasi!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }

    // ======== MENU AWAL ========
    static void tambahMenuAwal() {
        daftarMenu.add(new Menu("Nasi Goreng", 25000, "Makanan"));
        daftarMenu.add(new Menu("Ayam Bakar", 30000, "Makanan"));
        daftarMenu.add(new Menu("Mie Ayam", 20000, "Makanan"));
        daftarMenu.add(new Menu("Sate Ayam", 35000, "Makanan"));
        daftarMenu.add(new Menu("Es Teh Manis", 8000, "Minuman"));
        daftarMenu.add(new Menu("Kopi Hitam", 10000, "Minuman"));
        daftarMenu.add(new Menu("Jus Jeruk", 15000, "Minuman"));
        daftarMenu.add(new Menu("Air Mineral", 5000, "Minuman"));
    }

    // ======== MENU PELANGGAN ========
    static void menuPelanggan() {
        ArrayList<Menu> pesanan = new ArrayList<>();
        ArrayList<Integer> jumlahPesanan = new ArrayList<>();

        System.out.println("\n=== MENU PELANGGAN ===");
        tampilkanMenu("Makanan");
        tampilkanMenu("Minuman");

        while (true) {
            System.out.print("Masukkan nama menu yang ingin dipesan (atau 'selesai'): ");
            String namaPesanan = input.nextLine();

            if (namaPesanan.equalsIgnoreCase("selesai")) break;

            Menu item = cariMenu(namaPesanan);
            if (item != null) {
                System.out.print("Masukkan jumlah: ");
                int jumlah = input.nextInt();
                input.nextLine();
                pesanan.add(item);
                jumlahPesanan.add(jumlah);
            } else {
                System.out.println("Menu tidak ditemukan! Silakan coba lagi.");
            }
        }

        hitungDanCetakStruk(pesanan, jumlahPesanan);
    }

    // ======== MENU ADMIN ========
    static void menuAdmin() {
        boolean kembali = false;
        while (!kembali) {
            System.out.println("\n=== MENU ADMIN ===");
            System.out.println("1. Lihat Menu");
            System.out.println("2. Tambah Menu");
            System.out.println("3. Ubah Harga Menu");
            System.out.println("4. Hapus Menu");
            System.out.println("5. Kembali");
            System.out.print("Pilih: ");
            int pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    tampilkanMenu("Makanan");
                    tampilkanMenu("Minuman");
                    break;
                case 2:
                    tambahMenu();
                    break;
                case 3:
                    ubahHargaMenu();
                    break;
                case 4:
                    hapusMenu();
                    break;
                case 5:
                    kembali = true;
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }

    // ======== FUNGSI PENDUKUNG ========
    static void tampilkanMenu(String kategori) {
        System.out.println("\n--- Daftar " + kategori + " ---");
        int i = 1;
        for (Menu m : daftarMenu) {
            if (m.kategori.equalsIgnoreCase(kategori)) {
                m.tampilkanMenu(i);
            }
            i++;
        }
    }

    static Menu cariMenu(String nama) {
        for (Menu m : daftarMenu) {
            if (m.nama.equalsIgnoreCase(nama)) {
                return m;
            }
        }
        return null;
    }

    static void tambahMenu() {
        System.out.print("Masukkan nama menu baru: ");
        String nama = input.nextLine();
        System.out.print("Masukkan harga: ");
        double harga = input.nextDouble();
        input.nextLine();
        System.out.print("Masukkan kategori (Makanan/Minuman): ");
        String kategori = input.nextLine();
        daftarMenu.add(new Menu(nama, harga, kategori));
        System.out.println("Menu baru berhasil ditambahkan!");
    }

    static void ubahHargaMenu() {
        tampilkanMenu("Makanan");
        tampilkanMenu("Minuman");

        System.out.print("Masukkan nama menu yang ingin diubah: ");
        String nama = input.nextLine();
        Menu menu = cariMenu(nama);
        if (menu != null) {
            System.out.print("Masukkan harga baru: ");
            double hargaBaru = input.nextDouble();
            input.nextLine();
            System.out.print("Yakin ubah harga? (Ya/Tidak): ");
            String konfirmasi = input.nextLine();
            if (konfirmasi.equalsIgnoreCase("Ya")) {
                menu.harga = hargaBaru;
                System.out.println("Harga menu berhasil diubah!");
            } else {
                System.out.println("Perubahan dibatalkan.");
            }
        } else {
            System.out.println("Menu tidak ditemukan!");
        }
    }

    static void hapusMenu() {
        tampilkanMenu("Makanan");
        tampilkanMenu("Minuman");

        System.out.print("Masukkan nama menu yang ingin dihapus: ");
        String nama = input.nextLine();
        Menu menu = cariMenu(nama);
        if (menu != null) {
            System.out.print("Yakin hapus menu ini? (Ya/Tidak): ");
            String konfirmasi = input.nextLine();
            if (konfirmasi.equalsIgnoreCase("Ya")) {
                daftarMenu.remove(menu);
                System.out.println("Menu berhasil dihapus!");
            } else {
                System.out.println("Penghapusan dibatalkan.");
            }
        } else {
            System.out.println("Menu tidak ditemukan!");
        }
    }

    static void hitungDanCetakStruk(ArrayList<Menu> pesanan, ArrayList<Integer> jumlahPesanan) {
        double total = 0;
        boolean adaMinuman = false;

        System.out.println("\n=== STRUK PEMESANAN ===");
        System.out.printf("%-20s %-10s %-10s %-10s\n", "Menu", "Qty", "Harga", "Subtotal");
        System.out.println("------------------------------------------------");

        for (int i = 0; i < pesanan.size(); i++) {
            Menu item = pesanan.get(i);
            int qty = jumlahPesanan.get(i);
            double subtotal = item.harga * qty;
            System.out.printf("%-20s %-10d %-10.0f %-10.0f\n", item.nama, qty, item.harga, subtotal);
            total += subtotal;
            if (item.kategori.equalsIgnoreCase("Minuman")) {
                adaMinuman = true;
            }
        }

        double pajak = total * 0.10;
        double biayaLayanan = 20000;
        double diskon = 0;
        boolean promoBeliGratis = false;

        // Diskon
        if (total > 100000) {
            diskon = total * 0.10;
        } else if (total > 50000 && adaMinuman) {
            promoBeliGratis = true;
        }

        double totalSetelahDiskon = total - diskon + pajak + biayaLayanan;

        System.out.println("------------------------------------------------");
        System.out.printf("Subtotal: Rp %.0f\n", total);
        System.out.printf("Pajak (10%%): Rp %.0f\n", pajak);
        System.out.printf("Biaya Layanan: Rp %.0f\n", biayaLayanan);
        if (diskon > 0) {
            System.out.printf("Diskon 10%%: -Rp %.0f\n", diskon);
        }
        if (promoBeliGratis) {
            System.out.println("Promo: Beli 1 Gratis 1 (Minuman)");
        }
        System.out.println("------------------------------------------------");
        System.out.printf("Total Bayar: Rp %.0f\n", totalSetelahDiskon);
        System.out.println("================================================");
    }
}
