package q1;

import java.util.Date;

public final class StockReport extends Inventory {
    private Date reportDate;
    private String remarks;
    
    public StockReport(int id, Date createdDate, Date updatedDate, String warehouseName,
                       String location, String contactNumber, String categoryName, String categoryCode,
                       String supplierName, String supplierEmail, String supplierPhone,
                       String productName, double unitPrice, int stockLimit,
                       int quantityAvailable, int reorderLevel,
                       Date purchaseDate, int purchasedQuantity, String supplierNamePurchase,
                       Date saleDate, int soldQuantity, String customerName,
                       int totalItems, double stockValue,
                       Date reportDate, String remarks) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode,
              supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit,
              quantityAvailable, reorderLevel, purchaseDate, purchasedQuantity, supplierNamePurchase,
              saleDate, soldQuantity, customerName, totalItems, stockValue);
        this.reportDate = reportDate;
        this.remarks = remarks;
    }
    
    public Date getReportDate() {
        return reportDate;
    }
    
    public String getRemarks() {
        return remarks;
    }
    
    public void generateReport() {
        double totalStock = getTotalItems() * getUnitPrice();
        double totalSales = getSoldQuantity() * getUnitPrice();
        
        System.out.println("\n========== STOCK REPORT (27632) ==========");
        System.out.println("Report Date: " + reportDate);
        System.out.println("Total Stock Value: " + totalStock);
        System.out.println("Total Sales Value: " + totalSales);
        System.out.println("Remarks: " + remarks);
        System.out.println("==========================================\n");
    }
    
    @Override
    public String toString() {
        return "StockReport{" +
                super.toString() +
                ", reportDate=" + reportDate +
                ", remarks='" + remarks + '\'' +
                '}';
    }
}

