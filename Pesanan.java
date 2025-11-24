import java.util.ArrayList;
import java.util.List;

public class Pesanan {
    private String idPesanan;
    private String namaPemesan;
    private List<PesananItem> itemList;
    private boolean lunas;

    public Pesanan(String idPesanan, String namaPemesan) {
        this.idPesanan = idPesanan;
        this.namaPemesan = namaPemesan;
        this.itemList = new ArrayList<>();
        this.lunas = false;
    }

    public String getIdPesanan() { return idPesanan; }
    public String getNamaPemesan() { return namaPemesan; }
    public void setNamaPemesan(String namaPemesan) { this.namaPemesan = namaPemesan; }

    public boolean isLunas() { return lunas; }
    public void setLunas(boolean lunas) { this.lunas = lunas; }

    public void tambahItem(Menu m, int jumlah) {
        for (PesananItem pi : itemList) {
            if (pi.getMenu().getKode().equalsIgnoreCase(m.getKode())) {
                pi.addQuantity(jumlah);
                return;
            }
        }
        itemList.add(new PesananItem(m, jumlah));
    }

    public void hapusItem(String kodeMenu) {
        PesananItem found = null;
        for (PesananItem pi : itemList) {
            if (pi.getMenu().getKode().equalsIgnoreCase(kodeMenu)) {
                found = pi; break;
            }
        }
        if (found != null) {
            itemList.remove(found);
            System.out.println("Item " + kodeMenu + " dihapus dari pesanan.");
        } else {
            System.out.println("Item tidak ditemukan di pesanan.");
        }
    }

    public boolean isEmpty() { return itemList.isEmpty(); }

    public double hitungTotal() {
        double total = 0;
        for (PesananItem pi : itemList) {
            total += pi.getMenu().hitungTotal(pi.getQuantity());
        }
        return total;
    }

    public void tampilkanRingkasan() {
        System.out.printf("ID: %s | Pemesan: %s | Items: %d | Total: Rp %.0f | Status: %s\n",
                idPesanan, namaPemesan, itemList.size(), hitungTotal(), (lunas ? "LUNAS" : "BELUM"));
    }

    public void tampilkanDetail() {
        System.out.println("\n=== DETAIL PESANAN ===");
        System.out.println("ID Pesanan : " + idPesanan);
        System.out.println("Pemesan    : " + namaPemesan);
        System.out.println("Status     : " + (lunas ? "LUNAS" : "BELUM LUNAS"));
        System.out.println("Items:");
        for (PesananItem pi : itemList) {
            System.out.printf("- %s (%s) x%d = Rp %.0f\n", pi.getMenu().getNama(), pi.getMenu().getKode(),
                    pi.getQuantity(), pi.getMenu().hitungTotal(pi.getQuantity()));
        }
        System.out.printf("TOTAL BAYAR: Rp %.0f\n", hitungTotal());
    }
}
