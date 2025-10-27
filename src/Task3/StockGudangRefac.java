package Task3;


import java.util.ArrayList;
import java.util.Scanner;

public class StockGudangRefac {
    public static final int ArrayCorrrector = 1;
    public static final int ArrayCorrector = 1;
    private final Barang barang = new Barang(); //extract delegate atau extract class
    private final Scanner input = new Scanner(System.in);

    ArrayList<String> NamaBarang = barang.namaBarangList; //Rename Method / Variable
    ArrayList<Integer> StockBarang = barang.stokBarangList;
    ArrayList<Double> HargaBarang = barang.hargaBarangList;

    public static void main(String[] args) {
        StockGudangRefac app = new StockGudangRefac();
        app.run(() -> {
            System.out.println("=== SISTEM MANAJEMEN STOK GUDANG ===");
            System.out.println("1. Tambah Barang");
            System.out.println("2. Lihat Semua Barang");
            System.out.println("3. Update Stok");
            System.out.println("4. Update Harga");
            System.out.println("5. Hapus Barang");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");
        });
    }

    //ENCAPSULATION
    public ArrayList<String> getNamaBarangList() {
        return barang.namaBarangList;
    }

    public void setNamaBarangList(ArrayList<String> namaBarangList) {
        this.barang.namaBarangList = namaBarangList;
    }

    public ArrayList<Integer> getStokBarangList() {
        return barang.stokBarangList;
    }

    public void setStokBarangList(ArrayList<Integer> stokBarangList) {
        this.barang.stokBarangList = stokBarangList;
    }

    public ArrayList<Double> getHargaBarangList() {
        return barang.hargaBarangList;
    }

    public void setHargaBarangList(ArrayList<Double> hargaBarangList) {
        this.barang.hargaBarangList = hargaBarangList;
    }

    public void run(@org.jetbrains.annotations.NotNull Runnable runnable) {
        while (true) {
            runnable.run(); //parameter

            int pilihan = input.nextInt();
            input.nextLine();

            if (pilihan == 1) {
                tambahBarang();
            } else if (pilihan == 2) {
                lihatBarang();
            } else if (pilihan == 3) {
                updateStok();
            } else if (pilihan == 4) {
                updateHarga();
            } else if (pilihan == 5) {
                hapusBarang();
            } else if (pilihan == 6) {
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

        barang.namaBarangList.add(nama);
        barang.stokBarangList.add(stok);
        barang.hargaBarangList.add(harga);

        System.out.println("Barang berhasil ditambahkan!");
    }

    public void lihatBarang() {
        LihatBarang();
    }

    private void LihatBarang() {
        if (NamaBarang.isEmpty()) {
            System.out.println("Tidak ada barang di gudang.");
            return;
        }

        System.out.println("=== DAFTAR BARANG ===");
        for (int i = 0; i < NamaBarang.size(); i++) {
            System.out.println((i+1) + ". " + NamaBarang.get(i) +
                    " - Stok: " + StockBarang.get(i) +
                    " - Harga: Rp" + HargaBarang.get(i));
        }
    }

    public void updateStok() {
        lihatBarang();
        STOCK_UPDATE(); // EXTRACT METHOD
    }

    private void STOCK_UPDATE() {
        if (barang.namaBarangList.isEmpty()) return;

        System.out.print("Pilih nomor barang yang akan diupdate: ");
        int update = input.nextInt() - ArrayCorrrector;
        System.out.print("Masukkan stok baru: ");
        int stokBaru = input.nextInt();
        input.nextLine();

        if (update >= 0 && update < barang.stokBarangList.size()) {
            barang.stokBarangList.set(update, stokBaru);
            System.out.println("Stok berhasil diupdate!");
        } else {
            System.out.println("Nomor barang tidak valid!");
        }
    }

    public void updateHarga(){ //Rename Method
        UpdateHarga();
    }

    private void UpdateHarga() {
        lihatBarang();
        if (barang.namaBarangList.isEmpty()) return;

        System.out.print("Pilih nomor barang yang akan diupdate: ");
        int updateharga = input.nextInt() - ArrayCorrector;
        System.out.print("Masukkan Harga Baru: ");
        double hargabaru = input.nextDouble();
        input.nextLine();

        if (updateharga >= 0 && updateharga < barang.hargaBarangList.size()){
            barang.hargaBarangList.set(updateharga, hargabaru);
            System.out.println("Harga Sukses Diupdate!");
        } else {
            System.out.println("Nomor barang tidak valid!");
        }
    }

    public void hapusBarang() {
        HapusBarang();
    }

    private void HapusBarang() {
        lihatBarang();
        if (barang.namaBarangList.isEmpty()) return;

        System.out.print("Pilih nomor barang yang akan dihapus: ");
        int hapusbarang = input.nextInt() - 1;
        input.nextLine();

        if (hapusbarang >= 0 && hapusbarang < barang.namaBarangList.size()) {
            barang.namaBarangList.remove(hapusbarang);
            barang.stokBarangList.remove(hapusbarang);
            barang.hargaBarangList.remove(hapusbarang);
            System.out.println("Barang berhasil dihapus!");
        } else {
            System.out.println("Nomor barang tidak valid!");
        }
    }


}

