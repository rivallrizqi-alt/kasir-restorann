public abstract class Menu {
    private String kode;
    private String nama;
    private String kategori;
    private double harga;

    public Menu(String kode, String nama, String kategori, double harga) {
        this.kode = kode;
        this.nama = nama;
        this.kategori = kategori;
        this.harga = harga;
    }

    public String getKode() { return kode; }
    public void setKode(String kode) { this.kode = kode; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }

    public void displayInfo() {
        System.out.println("Kode: " + kode);
        System.out.println("Nama: " + nama);
        System.out.println("Kategori: " + kategori);
        System.out.printf("Harga: Rp %.0f\n", harga);
    }

    public double hitungTotal(int qty) {
        return harga * qty;
    }

    public abstract void displayDetail();
}
