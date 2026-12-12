package classes.warehouse;

import java.util.Date;
import java.util.List;

public class ReceiptInvoice extends Invoice {
    private String supplier;

    /**
     * 
     * @param number
     * @param date
     * @param invoiceLines
     * @param status
     * @param supplier
     */
    public ReceiptInvoice(String number, Date date, List<InvoiceLine> invoiceLines, InvoiceStatus status,
            String supplier) {
        super(number, date, invoiceLines, status);
        this.supplier = supplier;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    @Override
    public String toString() {
        return "ReceiptInvoice [number=" + number + ", supplier=" + supplier + ", date=" + date + ", invoiceLines="
                + invoiceLines + ", status=" + status + "]";
    }
    
}
