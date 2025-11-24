import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<Menu> katalog = new ArrayList<>();
    private static List<Pesanan> daftarPesanan = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Data contoh awal
        katalog.add(new Makanan("M001", "Nasi Goreng", "Makanan", 25000, 3));
        katalog.add(new Minuman("D001", "Es Teh Manis", "Minuman", 7000, true, 300));
        katalog.add(new Makanan("M002", "Ayam Bakar", "Makanan", 30000, 2));

        boolean running = true;
        while (running) {
            printMainMenu();
            String pilihan = sc.nextLine().trim();
            switch (pilihan) {
                case "1":
                    tambahDataMenuAtauPesanan();
                    break;
                case "2":
                    tampilkanData();
                    break;
                case "3":
                    cariDataMenu();
                    break;
                case "4":
                    ubahDataMenu();
                    break;
                case "5":
                    cekStatusPesanan();
                    break;
                case "6":
                    System.out.println("Keluar dari program. Terima kasih!");
                    running = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Coba lagi.");
            }
        }

        sc.close();
    }

    private static void printMainMenu() {
        System.out.println("\n=== APLIKASI KASIR RESTORAN (CONSOLE) ===");
        System.out.println("1. Tambah data (Menu atau Buat Pesanan)");
        System.out.println("2. Tampilkan data (Katalog Menu / Daftar Pesanan)");
        System.out.println("3. Cari data (cari Menu berdasarkan kode)");
        System.out.println("4. Ubah data (ubah Menu berdasarkan kode)");
        System.out.println("5. Cek status data (lihat detail Pesanan)");
        System.out.println("6. Keluar dari program");
        System.out.print("Pilih opsi: ");
    }

    private static void tambahDataMenuAtauPesanan() {
        System.out.println("\nTambah Data:");
        System.out.println("1. Tambah Item Menu");
        System.out.println("2. Buat Pesanan Baru");
        System.out.print("Pilih: ");
        String p = sc.nextLine().trim();
        if (p.equals("1")) {
            tambahItemMenu();
        } else if (p.equals("2")) {
            buatPesananBaru();
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    private static void tambahItemMenu() {
        System.out.print("Masukkan Kode Menu (ex M003/D002): ");
        String kode = sc.nextLine().trim();
        if (findMenuByKode(kode) != null) {
            System.out.println("Kode sudah ada di katalog. Gunakan ubah data untuk modifikasi.");
            return;
        }
        System.out.print("Nama Menu: ");
        String nama = sc.nextLine().trim();
        System.out.print("Tipe (1=Makanan, 2=Minuman): ");
        String tipe = sc.nextLine().trim();

        try {
            if (tipe.equals("1")) {
                System.out.print("Harga: ");
                double harga = Double.parseDouble(sc.nextLine().trim());
                System.out.print("Level kepedasan (1-5): ");
                int pedas = Integer.parseInt(sc.nextLine().trim());
                katalog.add(new Makanan(kode, nama, "Makanan", harga, pedas));
                System.out.println("Makanan berhasil ditambahkan.");
            } else if (tipe.equals("2")) {
                System.out.print("Harga: ");
                double harga = Double.parseDouble(sc.nextLine().trim());
                System.out.print("Apakah dingin? (true/false): ");
                boolean dingin = Boolean.parseBoolean(sc.nextLine().trim());
                System.out.print("Volume (ml): ");
                int vol = Integer.parseInt(sc.nextLine().trim());
                katalog.add(new Minuman(kode, nama, "Minuman", harga, dingin, vol));
                System.out.println("Minuman berhasil ditambahkan.");
            } else {
                System.out.println("Tipe tidak valid.");
            }
        } catch (NumberFormatException ex) {
            System.out.println("Input angka tidak valid. Operasi dibatalkan.");
        }
    }

    private static void buatPesananBaru() {
        System.out.print("Nama pemesan: ");
        String namaPemesan = sc.nextLine().trim();
        Pesanan p = new Pesanan( generatePesananId(), namaPemesan );
        boolean adding = true;
        while (adding) {
            System.out.println("\nKatalog Menu:");
            tampilkanKatalogRingkas();
            System.out.print("Masukkan kode menu yang ingin ditambahkan (atau ketik 'selesai'): ");
            String kode = sc.nextLine().trim();
            if (kode.equalsIgnoreCase("selesai")) {
                adding = false;
            } else {
                Menu m = findMenuByKode(kode);
                if (m == null) {
                    System.out.println("Menu dengan kode tersebut tidak ditemukan.");
                } else {
                    System.out.print("Jumlah: ");
                    try {
                        int qty = Integer.parseInt(sc.nextLine().trim());
                        p.tambahItem(m, qty);
                        System.out.println("Ditambahkan: " + m.getNama() + " x" + qty);
                    } catch (NumberFormatException ex) {
                        System.out.println("Jumlah tidak valid.");
                    }
                }
            }
        }
        if (!p.isEmpty()) {
            daftarPesanan.add(p);
            System.out.println("Pesanan berhasil dibuat. ID Pesanan: " + p.getIdPesanan());
        } else {
            System.out.println("Pesanan kosong. Tidak disimpan.");
        }
    }

    private static String generatePesananId() {
        return "P" + (daftarPesanan.size() + 1);
    }

    private static void tampilkanData() {
        System.out.println("\n1. Tampilkan Katalog Menu");
        System.out.println("2. Tampilkan Daftar Pesanan");
        System.out.print("Pilih: ");
        String p = sc.nextLine().trim();
        if (p.equals("1")) {
            tampilkanKatalogLengkap();
        } else if (p.equals("2")) {
            tampilkanDaftarPesanan();
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    private static void tampilkanKatalogLengkap() {
        System.out.println("\n=== KATALOG MENU ===");
        if (katalog.isEmpty()) {
            System.out.println("Katalog kosong.");
            return;
        }
        for (Menu m : katalog) {
            m.displayInfo();
            System.out.println("--------------------");
        }
    }

    private static void tampilkanKatalogRingkas() {
        for (Menu m : katalog) {
            System.out.printf("%s | %s | Rp %.0f\n", m.getKode(), m.getNama(), m.getHarga());
        }
    }

    private static void tampilkanDaftarPesanan() {
        System.out.println("\n=== DAFTAR PESANAN ===");
        if (daftarPesanan.isEmpty()) {
            System.out.println("Belum ada pesanan.");
            return;
        }
        for (Pesanan p : daftarPesanan) {
            p.tampilkanRingkasan();
            System.out.println("---------------------");
        }
    }

    private static void cariDataMenu() {
        System.out.print("Masukkan kode menu yang dicari: ");
        String kode = sc.nextLine().trim();
        Menu m = findMenuByKode(kode);
        if (m == null) {
            System.out.println("Menu tidak ditemukan.");
        } else {
            System.out.println("Detail Menu:");
            m.displayInfo();
        }
    }

    private static void ubahDataMenu() {
        System.out.print("Masukkan kode menu yang akan diubah: ");
        String kode = sc.nextLine().trim();
        Menu m = findMenuByKode(kode);
        if (m == null) {
            System.out.println("Menu tidak ditemukan.");
            return;
        }
        System.out.println("Mengubah menu: " + m.getNama());
        System.out.print("Nama baru (enter jika tidak diubah): ");
        String namaBaru = sc.nextLine().trim();
        if (!namaBaru.isEmpty()) m.setNama(namaBaru);

        System.out.print("Harga baru (enter jika tidak diubah): ");
        String hargaStr = sc.nextLine().trim();
        if (!hargaStr.isEmpty()) {
            try {
                double h = Double.parseDouble(hargaStr);
                m.setHarga(h);
            } catch (NumberFormatException ex) {
                System.out.println("Harga tidak valid, diabaikan.");
            }
        }

        if (m instanceof Makanan) {
            Makanan mm = (Makanan) m;
            System.out.print("Kepedasan baru (1-5) (enter jika tidak diubah): ");
            String ped = sc.nextLine().trim();
            if (!ped.isEmpty()) {
                try {
                    mm.setLevelKepedasan(Integer.parseInt(ped));
                } catch (NumberFormatException ex) {
                    System.out.println("Input tidak valid.");
                }
            }
        } else if (m instanceof Minuman) {
            Minuman dm = (Minuman) m;
            System.out.print("Apakah dingin? (true/false) (enter jika tidak diubah): ");
            String dingin = sc.nextLine().trim();
            if (!dingin.isEmpty()) {
                dm.setDingin(Boolean.parseBoolean(dingin));
            }
            System.out.print("Volume (ml) (enter jika tidak diubah): ");
            String vol = sc.nextLine().trim();
            if (!vol.isEmpty()) {
                try {
                    dm.setVolumeMl(Integer.parseInt(vol));
                } catch (NumberFormatException ex) {
                    System.out.println("Volume tidak valid.");
                }
            }
        }

        System.out.println("Perubahan disimpan.");
    }

    private static void cekStatusPesanan() {
        System.out.print("Masukkan ID Pesanan (ex P1): ");
        String id = sc.nextLine().trim();
        Pesanan p = findPesananById(id);
        if (p == null) {
            System.out.println("Pesanan tidak ditemukan.");
            return;
        }
        p.tampilkanDetail();
        System.out.println("\nOpsi:");
        System.out.println("1. Tambah item ke pesanan");
        System.out.println("2. Hapus item dari pesanan");
        System.out.println("3. Tandai lunas / bayar");
        System.out.println("4. Kembali");
        System.out.print("Pilih: ");
        String op = sc.nextLine().trim();
        switch (op) {
            case "1":
                System.out.print("Masukkan kode menu: ");
                String kode = sc.nextLine().trim();
                Menu m = findMenuByKode(kode);
                if (m == null) {
                    System.out.println("Menu tidak ditemukan.");
                } else {
                    System.out.print("Jumlah: ");
                    try {
                        int qty = Integer.parseInt(sc.nextLine().trim());
                        p.tambahItem(m, qty);
                        System.out.println("Item ditambahkan.");
                    } catch (NumberFormatException ex) {
                        System.out.println("Jumlah tidak valid.");
                    }
                }
                break;
            case "2":
                System.out.print("Masukkan kode menu yang ingin dihapus dari pesanan: ");
                String kodeHapus = sc.nextLine().trim();
                p.hapusItem(kodeHapus);
                break;
            case "3":
                p.setLunas(true);
                System.out.println("Pesanan ditandai LUNAS.");
                break;
            default:
                System.out.println("Kembali.");
        }
    }

    private static Menu findMenuByKode(String kode) {
        for (Menu m : katalog) {
            if (m.getKode().equalsIgnoreCase(kode)) return m;
        }
        return null;
    }

    private static Pesanan findPesananById(String id) {
        for (Pesanan p : daftarPesanan) {
            if (p.getIdPesanan().equalsIgnoreCase(id)) return p;
        }
        return null;
    }
}
