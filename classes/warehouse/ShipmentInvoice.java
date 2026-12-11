package classes.warehouse;

import java.util.Date;
import java.util.List;

public class ShipmentInvoice extends Invoice{
    private String customer;

    /**
     * 
     * @param number
     * @param date
     * @param invoiceLines
     * @param status
     * @param customer
     */
    public ShipmentInvoice(String number, Date date, List<InvoiceLine> invoiceLines, InvoiceStatus status,
            String customer) {
        super(number, date, invoiceLines, status);
        this.customer = customer;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    @Override
    public String toString() {
        return "ShipmentInvoice [number=" + number + ", customer=" + customer + ", date=" + date + ", invoiceLines="
                + invoiceLines + ", status=" + status + "]";
    }
    
}
