package q6;

import java.util.Date;
import java.util.Scanner;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class PayrollManagementMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        
        System.out.println("========== PAYROLL MANAGEMENT SYSTEM (27632) ==========");
        
        try {
            // Create Employee
            System.out.println("\n--- Enter Employee Details ---");
            System.out.print("Enter Employee ID (>= 1000): ");
            String employeeID = scanner.nextLine();
            
            System.out.print("Enter Full Name: ");
            String fullName = scanner.nextLine();
            
            System.out.print("Enter Position: ");
            String position = scanner.nextLine();
            
            System.out.print("Enter Base Salary: ");
            double baseSalary = scanner.nextDouble();
            scanner.nextLine();
            
            System.out.print("Is RSSB Registered? (true/false): ");
            boolean rssbRegistered = scanner.nextBoolean();
            scanner.nextLine();
            
            Date now = new Date();
            Employee employee = new Employee(
                1, now, now, "ABC Corporation", "ABC001", "12345678", "hr@abc.com",
                "IT Department", "IT001", "John Manager",
                employeeID, fullName, position, baseSalary, rssbRegistered
            );
            
            System.out.println("\n--- Employee Created ---");
            System.out.println("27632 - " + employee.toString());
            
            // Create PayrollPeriod
            System.out.println("\n--- Enter Payroll Period Details ---");
            System.out.print("Enter Month (1-12): ");
            int month = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter Year (>= 2000): ");
            int year = scanner.nextInt();
            scanner.nextLine();
            
            Calendar cal = Calendar.getInstance();
            cal.set(year, month - 1, 1);
            Date startDate = cal.getTime();
            cal.set(year, month - 1, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
            Date endDate = cal.getTime();
            
            PayrollPeriod period = new PayrollPeriod(
                1, now, now, "ABC Corporation", "ABC001", "12345678", "hr@abc.com",
                "IT Department", "IT001", "John Manager",
                employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate
            );
            
            System.out.println("\n--- Payroll Period Created ---");
            System.out.println("27632 - " + period.toString());
            
            // Create SalaryStructure
            System.out.println("\n--- Enter Salary Structure Details ---");
            System.out.print("Enter Basic Pay: ");
            double basicPay = scanner.nextDouble();
            scanner.nextLine();
            
            System.out.print("Enter Transport Allowance: ");
            double transportAllowance = scanner.nextDouble();
            scanner.nextLine();
            
            System.out.print("Enter Housing Allowance: ");
            double housingAllowance = scanner.nextDouble();
            scanner.nextLine();
            
            SalaryStructure salaryStructure = new SalaryStructure(
                1, now, now, "ABC Corporation", "ABC001", "12345678", "hr@abc.com",
                "IT Department", "IT001", "John Manager",
                employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance
            );
            
            System.out.println("\n--- Salary Structure Created ---");
            System.out.println("27632 - " + salaryStructure.toString());
            
            // Create Deduction
            double rssbContribution = basicPay * 0.05; // 5% of basic pay
            System.out.println("\n--- Enter Deduction Details ---");
            System.out.println("RSSB Contribution (5% of basic pay): " + rssbContribution);
            System.out.print("Enter PAYE Tax: ");
            double payeTax = scanner.nextDouble();
            scanner.nextLine();
            
            System.out.print("Enter Loan Deduction: ");
            double loanDeduction = scanner.nextDouble();
            scanner.nextLine();
            
            Deduction deduction = new Deduction(
                1, now, now, "ABC Corporation", "ABC001", "12345678", "hr@abc.com",
                "IT Department", "IT001", "John Manager",
                employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance,
                rssbContribution, payeTax, loanDeduction
            );
            
            System.out.println("\n--- Deduction Created ---");
            System.out.println("27632 - " + deduction.toString());
            
            // Create Allowance
            System.out.println("\n--- Enter Allowance Details ---");
            System.out.print("Enter Overtime Hours: ");
            double overtimeHours = scanner.nextDouble();
            scanner.nextLine();
            
            System.out.print("Enter Overtime Rate: ");
            double overtimeRate = scanner.nextDouble();
            scanner.nextLine();
            
            System.out.print("Enter Bonus: ");
            double bonus = scanner.nextDouble();
            scanner.nextLine();
            
            Allowance allowance = new Allowance(
                1, now, now, "ABC Corporation", "ABC001", "12345678", "hr@abc.com",
                "IT Department", "IT001", "John Manager",
                employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance,
                rssbContribution, payeTax, loanDeduction,
                overtimeHours, overtimeRate, bonus
            );
            
            System.out.println("\n--- Allowance Created ---");
            System.out.println("27632 - " + allowance.toString());
            
            // Calculate payroll values
            double overtimePay = overtimeHours * overtimeRate;
            double grossSalary = basicPay + transportAllowance + housingAllowance + overtimePay + bonus;
            double totalDeductions = rssbContribution + payeTax + loanDeduction;
            double netSalary = grossSalary - totalDeductions;
            
            Payroll payroll = new Payroll(
                1, now, now, "ABC Corporation", "ABC001", "12345678", "hr@abc.com",
                "IT Department", "IT001", "John Manager",
                employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance,
                rssbContribution, payeTax, loanDeduction,
                overtimeHours, overtimeRate, bonus,
                grossSalary, totalDeductions, netSalary
            );
            
            System.out.println("\n--- Payroll Created ---");
            System.out.println("27632 - " + payroll.toString());
            
            // Create Payslip
            Payslip payslip = new Payslip(
                1, now, now, "ABC Corporation", "ABC001", "12345678", "hr@abc.com",
                "IT Department", "IT001", "John Manager",
                employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance,
                rssbContribution, payeTax, loanDeduction,
                overtimeHours, overtimeRate, bonus,
                grossSalary, totalDeductions, netSalary,
                "PSL" + employeeID + month + year, new Date()
            );
            
            System.out.println("\n--- Payslip Created ---");
            System.out.println("27632 - " + payslip.toString());
            payslip.generatePayslip();
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}

