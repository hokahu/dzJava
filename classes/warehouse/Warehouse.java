package classes.warehouse;
import java.util.List;

public class Warehouse {
    private String name;
    private String adress;
    private List<Cell> cells;
    private List<Storekeeper> storekeepers;

    /**
     * 
     * @param name
     * @param adress
     * @param cells
     * @param storekeepers
     */
    public Warehouse(String name, String adress, List<Cell> cells, List<Storekeeper> storekeepers) {
        this.name = name;
        this.adress = adress;
        this.cells = cells;
        this.storekeepers = storekeepers;
    }

    /**
     * 
     * @param p
     * @return totalStock
     */
    public int totalStock(Product p)
    {
        return 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAdress() {
        return adress;
    }

    public void setAdress(String adress) {
        this.adress = adress;
    }

    public List<Cell> getCells() {
        return cells;
    }

    public void setCells(List<Cell> cells) {
        this.cells = cells;
    }

    public List<Storekeeper> getStorekeepers() {
        return storekeepers;
    }

    public void setStorekeepers(List<Storekeeper> storekeepers) {
        this.storekeepers = storekeepers;
    }

    @Override
    public String toString() {
        return "Warehouse [name=" + name + ", adress=" + adress + "]";
    }
    
}