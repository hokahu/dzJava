package classes.warehouse;
import java.util.List;

public class Storekeeper {
    private String name;
    private String personnelNumber;
    private List<Invoice> invoices;
    
    /**
     * 
     * @param name
     * @param personnelNumber
     * @param invoices
     */
    public Storekeeper(String name, String personnelNumber, List<Invoice> invoices) {
        this.name = name;
        this.personnelNumber = personnelNumber;
        this.invoices = invoices;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPersonnelNumber() {
        return personnelNumber;
    }

    public void setPersonnelNumber(String personnelNumber) {
        this.personnelNumber = personnelNumber;
    }

    public List<Invoice> getInvoices() {
        return invoices;
    }

    public void setInvoices(List<Invoice> invoices) {
        this.invoices = invoices;
    }

    @Override
    public String toString() {
        return "Storekeeper [name=" + name + ", personnelNumber=" + personnelNumber + "]";
    }
    
}
