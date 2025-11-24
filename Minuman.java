public class Minuman extends Menu {
    private boolean dingin;
    private int volumeMl;
    private String penyajian;

    public Minuman(String kode, String nama, String kategori, double harga, boolean dingin, int volumeMl) {
        super(kode, nama, kategori, harga);
        this.dingin = dingin;
        this.volumeMl = volumeMl;
        this.penyajian = dingin ? "Gelas Dingin" : "Gelas Biasa";
    }

    public boolean isDingin() { return dingin; }
    public void setDingin(boolean dingin) {
        this.dingin = dingin;
        this.penyajian = dingin ? "Gelas Dingin" : "Gelas Biasa";
    }

    public int getVolumeMl() { return volumeMl; }
    public void setVolumeMl(int volumeMl) { this.volumeMl = volumeMl; }

    public String getPenyajian() { return penyajian; }
    public void setPenyajian(String penyajian) { this.penyajian = penyajian; }

    public String cocokUntukCuaca(String cuaca) {
        if (dingin && cuaca.equalsIgnoreCase("panas")) return "Cocok";
        return "Biasa";
    }

    public int perkiraanKalori() {
        return (int) (0.5 * volumeMl / 10);
    }

    @Override
    public void displayDetail() {
        displayInfo();
        System.out.println("Dingin: " + (dingin ? "Ya" : "Tidak"));
        System.out.println("Volume: " + volumeMl + " ml");
        System.out.println("Penyajian: " + penyajian);
    }
}
