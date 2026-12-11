package classes.warehouse;
import java.util.HashMap;
import java.util.Map;

public class Cell {
    private String code;
    private int capacity;
    private Map<Product ,StockItem> items = new HashMap<Product ,StockItem>(); //Product:Stockitem
    /**
     * 
     * @param code
     * @param capacity
     */
    public Cell(String code, int capacity) {
        this.code = code;
        this.capacity = capacity;
    }
    /**
     * 
     * @return freeSpace
     */
    public int freeSpace()
    {
        int capacityUsed = 0;
        for (StockItem item : items.values())
        {
            capacityUsed += item.getQuantity();
        }
        return this.capacity - capacityUsed;
    };
    /**
     * 
     * @param p
     * @param qty
     */
    public void put(Product p, int qty)
    {
        if (qty <= this.freeSpace())
        {
            if (items.containsKey(p))
            {
                StockItem item = items.get(p);
                item.setQuantity(item.getQuantity() + qty);
            }
            else
            {
                items.put(p,new StockItem(qty, p));
            }
        }
        else
        {
            throw new IllegalStateException("недостаточно свободного места в ячейке");
        }
    };
    /**
     * 
     * @param p
     * @param qty
     */
    public void take(Product p, int qty)
    {
        if (items.containsKey(p))
        {
            StockItem item = items.get(p);
            if (item.getQuantity() < qty)
            {
                throw new IllegalStateException("недостаточно объектов в ячейке");
            }
            else if(item.getQuantity() == qty)
            {
                items.remove(p);
            }
            else
            {
                item.setQuantity(item.getQuantity() - qty);
            }
        }
    };
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public Map<Product ,StockItem> getItems() {
        return items;
    }

    public void setItems(Map<Product ,StockItem> items) {
        this.items = items;
    }

    @Override
    public String toString() {
        return "Cell [code=" + code + ", capacity=" + capacity + ", items=" + items + "]";
    }
}
