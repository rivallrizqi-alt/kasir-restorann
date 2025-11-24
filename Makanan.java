public class Makanan extends Menu {
    private int levelKepedasan;
    private int stok;
    private String catatan;

    public Makanan(String kode, String nama, String kategori, double harga, int levelKepedasan) {
        super(kode, nama, kategori, harga);
        this.levelKepedasan = levelKepedasan;
        this.stok = 10;
        this.catatan = "-";
    }

    public int getLevelKepedasan() { return levelKepedasan; }
    public void setLevelKepedasan(int levelKepedasan) { this.levelKepedasan = levelKepedasan; }

    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = stok; }

    public String getCatatan() { return catatan; }
    public void setCatatan(String catatan) { this.catatan = catatan; }

    public boolean reduceStok(int qty) {
        if (qty <= stok) {
            stok -= qty;
            return true;
        } else {
            return false;
        }
    }

    public String infoKepedasan() {
        return "Level kepedasan: " + levelKepedasan;
    }

    @Override
    public void displayDetail() {
        displayInfo();
        System.out.println(infoKepedasan());
        System.out.println("Stok: " + stok);
        System.out.println("Catatan: " + catatan);
    }
}
