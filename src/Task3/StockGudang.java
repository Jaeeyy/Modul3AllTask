package Task3;

import java.util.ArrayList;
import java.util.Scanner;

public class StockGudang {
    private ArrayList<String> namaBarangList = new ArrayList<>();
    private ArrayList<Integer> stokBarangList = new ArrayList<>();
    private ArrayList<Double> hargaBarangList = new ArrayList<>();
    private Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        StockGudang app = new StockGudang();
        app.run();
    }

    public void run() {
        while (true) {
            System.out.println("=== SISTEM MANAJEMEN STOK GUDANG ===");
            System.out.println("1. Tambah Barang");
            System.out.println("2. Lihat Semua Barang");
            System.out.println("3. Update Stok");
            System.out.println("4. Update Harga");
            System.out.println("5. Hapus Barang");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");

            int pilihan = input.nextInt();
            input.nextLine();

            if (pilihan == 1) {
                tambahBarang();
            } else if (pilihan == 2) {
                lihatBarang();
            } else if (pilihan == 3) {
                updateStok();
            } else if (pilihan == 4) {
                updateharga();
            } else if (pilihan == 5) {
                hapusBarang();
            } else if (pilihan == 6){
                System.out.println("Terima Kasih!");
                break;
            } else {
                System.out.println("Pilihan Tidak Valid!");
            }
        }
    }

    public void tambahBarang() {
        System.out.print("Masukkan nama barang: ");
        String nama = input.nextLine();
        System.out.print("Masukkan stok awal: ");
        int stok = input.nextInt();
        System.out.print("Masukkan harga: ");
        double harga = input.nextDouble();
        input.nextLine();

        namaBarangList.add(nama);
        stokBarangList.add(stok);
        hargaBarangList.add(harga);

        System.out.println("Barang berhasil ditambahkan!");
    }

    public void lihatBarang() {
        if (namaBarangList.isEmpty()) {
            System.out.println("Tidak ada barang di gudang.");
            return;
        }

        System.out.println("=== DAFTAR BARANG ===");
        for (int i = 0; i < namaBarangList.size(); i++) {
            System.out.println((i+1) + ". " + namaBarangList.get(i) +
                    " - Stok: " + stokBarangList.get(i) +
                    " - Harga: Rp" + hargaBarangList.get(i));
        }
    }

    public void updateStok() {
        lihatBarang();
        if (namaBarangList.isEmpty()) return;

        System.out.print("Pilih nomor barang yang akan diupdate: ");
        int update = input.nextInt() - 1;
        System.out.print("Masukkan stok baru: ");
        int stokBaru = input.nextInt();
        input.nextLine();

        if (update >= 0 && update < stokBarangList.size()) {
            stokBarangList.set(update, stokBaru);
            System.out.println("Stok berhasil diupdate!");
        } else {
            System.out.println("Nomor barang tidak valid!");
        }
    }

    public void updateharga(){
        lihatBarang();
        if (namaBarangList.isEmpty()) return;

        System.out.print("Pilih nomor barang yang akan diupdate: ");
        int updateharga = input.nextInt() -1;
        System.out.print("Masukkan Harga Baru: ");
        double hargabaru = input.nextDouble();
        input.nextLine();

        if (updateharga >= 0 && updateharga <hargaBarangList.size()){
            hargaBarangList.set(updateharga, hargabaru);
            System.out.println("Harga Sukses Diupdate!");
        } else {
            System.out.println("Nomor barang tidak valid!");
        }
    }

    public void hapusBarang() {
        lihatBarang();
        if (namaBarangList.isEmpty()) return;

        System.out.print("Pilih nomor barang yang akan dihapus: ");
        int index = input.nextInt() - 1;
        input.nextLine();

        if (index >= 0 && index < namaBarangList.size()) {
            namaBarangList.remove(index);
            stokBarangList.remove(index);
            hargaBarangList.remove(index);
            System.out.println("Barang berhasil dihapus!");
        } else {
            System.out.println("Nomor barang tidak valid!");
        }
    }
}