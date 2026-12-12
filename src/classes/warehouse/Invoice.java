package classes.warehouse;
import java.util.Date;
import java.util.List;

abstract class Invoice {
    protected String number;
    protected Date date;
    protected List<InvoiceLine> invoiceLines;
    protected InvoiceStatus status;
    /**
     * 
     * @param number
     * @param date
     * @param invoiceLines
     * @param status
     */
    public Invoice(String number, Date date, List<InvoiceLine> invoiceLines, InvoiceStatus status) {
        this.number = number;
        this.date = date;
        this.invoiceLines = invoiceLines;
        this.status = status;
    }
    /**
     * 
     * @param p
     * @param qti
     * @param c
     */
    public void addLine(Product p, int qti, Cell c){};
    public void post(){};

    /**
     * 
     * @return totalQuantity
     */
    public int totalQuantity()
    {
        return 0;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public List<InvoiceLine> getInvoiceLines() {
        return invoiceLines;
    }

    public void setInvoiceLines(List<InvoiceLine> invoiceLines) {
        this.invoiceLines = invoiceLines;
    }

    public InvoiceStatus getStatus() {
        return status;
    }

    public void setStatus(InvoiceStatus status) {
        this.status = status;
    };
}
