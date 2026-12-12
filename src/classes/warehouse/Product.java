package classes.warehouse;

public class Product {
    private String sku;
    private String name;
    private String unit;
    private double price;

    /**
     * 
     * @param sku
     * @param name
     * @param unit
     * @param price
     */
    public Product(String sku, String name, String unit, double price) {
        this.sku = sku;
        this.name = name;
        this.unit = unit;
        this.price = price;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        if (price < 0)
        {
            throw new IllegalArgumentException("цена не может быть меньше 0");
        }
        else
        {
            this.price = price;
        }
    }

    @Override
    public String toString() {
        return "Product [sku=" + sku + ", name=" + name + ", unit=" + unit + ", price=" + price + "]";
    }
    
}
