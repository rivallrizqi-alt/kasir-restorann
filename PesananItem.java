public class PesananItem {
    private Menu menu;
    private int quantity;

    public PesananItem(Menu menu, int quantity) {
        this.menu = menu;
        this.quantity = quantity;
    }

    public Menu getMenu() { return menu; }
    public int getQuantity() { return quantity; }

    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void addQuantity(int more) { this.quantity += more; }
}
