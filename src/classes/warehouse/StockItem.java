package classes.warehouse;

public class StockItem {
    private int quantity;
    private Product products;

    /**
     * 
     * @param quantity
     * @param products
     */
    public StockItem(int quantity, Product products) {
        this.quantity = quantity;
        this.products = products;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Product getProducts() {
        return products;
    }

    public void setProducts(Product products) {
        this.products = products;
    }

    @Override
    public String toString() {
        return "StockItem [quantity=" + quantity + ", products=" + products + "]";
    }
    
}
