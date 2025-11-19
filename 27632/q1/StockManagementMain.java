package q1;

import java.util.Date;
import java.util.Scanner;
import java.text.SimpleDateFormat;

public class StockManagementMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        
        System.out.println("========== STOCK MANAGEMENT SYSTEM (27632) ==========");
        
        try {
            // Create Product
            System.out.println("\n--- Enter Product Details ---");
            System.out.print("Enter Product ID: ");
            int productId = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter Product Name: ");
            String productName = scanner.nextLine();
            
            System.out.print("Enter Unit Price: ");
            double unitPrice = scanner.nextDouble();
            scanner.nextLine();
            
            System.out.print("Enter Stock Limit: ");
            int stockLimit = scanner.nextInt();
            scanner.nextLine();
            
            Date now = new Date();
            Product product = new Product(
                productId, now, now, "Main Warehouse", "Kigali", "1234567890",
                "Electronics", "ELC001", "Tech Supplier", "supplier@tech.com", "0987654321",
                productName, unitPrice, stockLimit
            );
            
            System.out.println("\n--- Product Created ---");
            System.out.println("27632 - " + product.toString());
            
            // Create Sale
            System.out.println("\n--- Enter Sale Details ---");
            System.out.print("Enter Sale ID: ");
            int saleId = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter Sold Quantity: ");
            int soldQuantity = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter Customer Name: ");
            String customerName = scanner.nextLine();
            
            System.out.print("Enter Sale Date (yyyy-MM-dd): ");
            String saleDateStr = scanner.nextLine();
            Date saleDate = dateFormat.parse(saleDateStr);
            
            Date purchaseDate = new Date();
            Sale sale = new Sale(
                saleId, now, now, "Main Warehouse", "Kigali", "1234567890",
                "Electronics", "ELC001", "Tech Supplier", "supplier@tech.com", "0987654321",
                productName, unitPrice, stockLimit, 100, 20,
                purchaseDate, 50, "Tech Supplier",
                saleDate, soldQuantity, customerName
            );
            
            System.out.println("\n--- Sale Created ---");
            System.out.println("27632 - " + sale.toString());
            
            // Create StockReport
            StockReport report = new StockReport(
                saleId, now, now, "Main Warehouse", "Kigali", "1234567890",
                "Electronics", "ELC001", "Tech Supplier", "supplier@tech.com", "0987654321",
                productName, unitPrice, stockLimit, 100, 20,
                purchaseDate, 50, "Tech Supplier",
                saleDate, soldQuantity, customerName,
                100, unitPrice * 100,
                new Date(), "Monthly stock report"
            );
            
            System.out.println("\n--- Stock Report ---");
            System.out.println("27632 - " + report.toString());
            report.generateReport();
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}

