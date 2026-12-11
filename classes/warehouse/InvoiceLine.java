package classes.warehouse;

public class InvoiceLine {
    private int quantity;
    private double price;
    private Cell cells;
    private Product products;
    
    /**
     * 
     * @param quantity
     * @param price
     * @param cells
     * @param products
     */
    public InvoiceLine(int quantity, double price, Cell cells, Product products) {
        this.quantity = quantity;
        this.price = price;
        this.cells = cells;
        this.products = products;
    }
    /**
     * 
     * @return subtotal
     */
    public double subtotal()
    {
        return 0;
    }
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Cell getCells() {
        return cells;
    }

    public void setCells(Cell cells) {
        this.cells = cells;
    }

    public Product getProducts() {
        return products;
    }

    public void setProducts(Product products) {
        this.products = products;
    }

    @Override
    public String toString() {
        return "InvoiceLine [quantity=" + quantity + ", price=" + price + ", cells=" + cells + ", products=" + products
                + "]";
    };

}
