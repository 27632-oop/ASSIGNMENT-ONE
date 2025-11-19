package q3;

import java.util.Date;
import java.util.Scanner;
import java.text.SimpleDateFormat;

public class TaxAdministrationMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        
        System.out.println("========== TAX ADMINISTRATION SYSTEM (27632) ==========");
        
        try {
            // Create Employee
            System.out.println("\n--- Enter Employee Details ---");
            System.out.print("Enter Employee ID: ");
            int employeeId = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter Employee Name: ");
            String employeeName = scanner.nextLine();
            
            System.out.print("Enter Salary: ");
            double salary = scanner.nextDouble();
            scanner.nextLine();
            
            System.out.print("Enter Employee TIN (9 digits): ");
            String employeeTIN = scanner.nextLine();
            
            Date now = new Date();
            Employee employee = new Employee(
                employeeId, now, now, "Rwanda Revenue Authority", "Kigali", "rra@rra.gov.rw",
                "Income Tax", 0.15, "IT001",
                "123456789", "John Taxpayer", "Kigali, Rwanda",
                "ABC Company", "987654321", "1234567890",
                employeeName, salary, employeeTIN
            );
            
            System.out.println("\n--- Employee Created ---");
            System.out.println("27632 - " + employee.toString());
            
            // Create TaxDeclaration
            System.out.println("\n--- Enter Tax Declaration Details ---");
            System.out.print("Enter Declaration ID: ");
            int declarationId = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter Declaration Month: ");
            String declarationMonth = scanner.nextLine();
            
            System.out.print("Enter Total Income: ");
            double totalIncome = scanner.nextDouble();
            scanner.nextLine();
            
            TaxDeclaration taxDeclaration = new TaxDeclaration(
                declarationId, now, now, "Rwanda Revenue Authority", "Kigali", "rra@rra.gov.rw",
                "Income Tax", 0.15, "IT001",
                "123456789", "John Taxpayer", "Kigali, Rwanda",
                "ABC Company", "987654321", "1234567890",
                employeeName, salary, employeeTIN,
                declarationMonth, totalIncome
            );
            
            System.out.println("\n--- Tax Declaration Created ---");
            System.out.println("27632 - " + taxDeclaration.toString());
            
            // Create TaxRecord
            TaxRecord taxRecord = new TaxRecord(
                declarationId, now, now, "Rwanda Revenue Authority", "Kigali", "rra@rra.gov.rw",
                "Income Tax", 0.15, "IT001",
                "123456789", "John Taxpayer", "Kigali, Rwanda",
                "ABC Company", "987654321", "1234567890",
                employeeName, salary, employeeTIN,
                declarationMonth, totalIncome,
                new Date(), totalIncome * 0.15,
                new Date(), totalIncome * 0.15,
                "RCP" + declarationId, totalIncome * 0.15
            );
            
            System.out.println("\n--- Tax Record Created ---");
            System.out.println("27632 - " + taxRecord.toString());
            taxRecord.computeTax();
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}

