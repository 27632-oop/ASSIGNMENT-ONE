package q4;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;
import java.text.SimpleDateFormat;

public class ProcurementManagementMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        
        System.out.println("========== PROCUREMENT MANAGEMENT SYSTEM (27632) ==========");
        
        try {
            // Create Supplier
            System.out.println("\n--- Enter Supplier Details ---");
            System.out.print("Enter Supplier ID: ");
            int supplierId = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter Supplier Name: ");
            String supplierName = scanner.nextLine();
            
            System.out.print("Enter Supplier TIN (9 digits): ");
            String supplierTIN = scanner.nextLine();
            
            System.out.print("Enter Contact (10 digits): ");
            String contact = scanner.nextLine();
            
            Date now = new Date();
            Supplier supplier = new Supplier(
                supplierId, now, now, "ABC Corporation", "Kigali, Rwanda", "procurement@abc.com",
                "Procurement", "PROC001",
                supplierName, supplierTIN, contact
            );
            
            System.out.println("\n--- Supplier Created ---");
            System.out.println("27632 - " + supplier.toString());
            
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
            
            System.out.print("Enter Quantity: ");
            int quantity = scanner.nextInt();
            scanner.nextLine();
            
            Product product = new Product(
                productId, now, now, "ABC Corporation", "Kigali, Rwanda", "procurement@abc.com",
                "Procurement", "PROC001",
                supplierName, supplierTIN, contact,
                productName, unitPrice, quantity
            );
            
            System.out.println("\n--- Product Created ---");
            System.out.println("27632 - " + product.toString());
            
            // Create sample invoices for calculation
            List<Invoice> invoices = new ArrayList<>();
            
            Invoice invoice1 = new Invoice(
                productId, now, now, "ABC Corporation", "Kigali, Rwanda", "procurement@abc.com",
                "Procurement", "PROC001",
                supplierName, supplierTIN, contact,
                productName, unitPrice, quantity,
                "PO001", now, unitPrice * quantity,
                now, "Delivery Company",
                "John Inspector", "Passed", "Quality approved",
                "INV001", unitPrice * quantity
            );
            
            Invoice invoice2 = new Invoice(
                productId + 1, now, now, "ABC Corporation", "Kigali, Rwanda", "procurement@abc.com",
                "Procurement", "PROC001",
                supplierName, supplierTIN, contact,
                "Product 2", 500.0, 20,
                "PO002", now, 10000.0,
                now, "Delivery Company",
                "Jane Inspector", "Passed", "Quality approved",
                "INV002", 10000.0
            );
            
            invoices.add(invoice1);
            invoices.add(invoice2);
            
            // Create ProcurementReport
            ProcurementReport report = new ProcurementReport(
                productId, now, now, "ABC Corporation", "Kigali, Rwanda", "procurement@abc.com",
                "Procurement", "PROC001",
                supplierName, supplierTIN, contact,
                productName, unitPrice, quantity,
                "PO001", now, unitPrice * quantity,
                now, "Delivery Company",
                "John Inspector", "Passed", "Quality approved",
                "INV001", unitPrice * quantity,
                new Date(), "Monthly procurement summary"
            );
            
            System.out.println("\n--- Procurement Report Created ---");
            System.out.println("27632 - " + report.toString());
            report.calculateTotal(invoices);
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}

