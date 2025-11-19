package q4;

import java.util.Date;
import java.util.List;

public final class ProcurementReport extends Invoice {
    private Date reportDate;
    private String summary;
    
    public ProcurementReport(int id, Date createdDate, Date updatedDate, String orgName, String address, String contactEmail,
                             String deptName, String deptCode,
                             String supplierName, String supplierTIN, String contact,
                             String productName, double unitPrice, int quantity,
                             String poNumber, Date orderDate, double totalAmount,
                             Date deliveryDate, String deliveredBy,
                             String inspectorName, String status, String remarks,
                             String invoiceNo, double invoiceAmount,
                             Date reportDate, String summary) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode,
              supplierName, supplierTIN, contact, productName, unitPrice, quantity,
              poNumber, orderDate, totalAmount, deliveryDate, deliveredBy,
              inspectorName, status, remarks, invoiceNo, invoiceAmount);
        this.reportDate = reportDate;
        this.summary = summary;
    }
    
    public Date getReportDate() {
        return reportDate;
    }
    
    public String getSummary() {
        return summary;
    }
    
    public double calculateTotal(List<Invoice> invoices) {
        double total = 0.0;
        for (Invoice invoice : invoices) {
            total += invoice.getInvoiceAmount();
        }
        
        System.out.println("\n========== PROCUREMENT TOTAL (27632) ==========");
        System.out.println("Report Date: " + reportDate);
        System.out.println("Number of Invoices: " + invoices.size());
        System.out.println("Total Amount: " + total);
        System.out.println("Summary: " + summary);
        System.out.println("==============================================\n");
        
        return total;
    }
    
    @Override
    public String toString() {
        return "ProcurementReport{" +
                super.toString() +
                ", reportDate=" + reportDate +
                ", summary='" + summary + '\'' +
                '}';
    }
}

