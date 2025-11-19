package q6;

import java.util.Date;
import java.text.SimpleDateFormat;

public final class Payslip extends Payroll {
    private String payslipNumber;
    private Date issueDate;
    
    public Payslip(int id, Date createdDate, Date updatedDate, String orgName, String orgCode, 
                   String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   String employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, Date startDate, Date endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double rssbContribution, double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus,
                   double grossSalary, double totalDeductions, double netSalary,
                   String payslipNumber, Date issueDate) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName,
              employeeID, fullName, position, baseSalary, rssbRegistered, month, year, startDate, endDate,
              basicPay, transportAllowance, housingAllowance, rssbContribution, payeTax, loanDeduction,
              overtimeHours, overtimeRate, bonus, grossSalary, totalDeductions, netSalary);
        this.payslipNumber = payslipNumber;
        this.issueDate = issueDate;
    }
    
    public String getPayslipNumber() {
        return payslipNumber;
    }
    
    public Date getIssueDate() {
        return issueDate;
    }
    
    public void generatePayslip() {
        // Calculate values
        double basicPay = getBasicPay();
        double transportAllowance = getTransportAllowance();
        double housingAllowance = getHousingAllowance();
        double overtimePay = getOvertimeHours() * getOvertimeRate();
        double bonus = getBonus();
        
        // Gross Salary = Basic + Allowances
        double grossSalary = basicPay + transportAllowance + housingAllowance + overtimePay + bonus;
        
        // Deductions
        double rssbContribution = getRssbContribution();
        double payeTax = getPayeTax();
        double loanDeduction = getLoanDeduction();
        double totalDeductions = rssbContribution + payeTax + loanDeduction;
        
        // Net Salary = Gross - Deductions
        double netSalary = grossSalary - totalDeductions;
        
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        
        System.out.println("\n==========================================");
        System.out.println("         PAYSLIP (27632)");
        System.out.println("==========================================");
        System.out.println("Payslip Number: " + payslipNumber);
        System.out.println("Issue Date: " + dateFormat.format(issueDate));
        System.out.println("Employee ID: " + getEmployeeID());
        System.out.println("Full Name: " + getFullName());
        System.out.println("Position: " + getPosition());
        System.out.println("Department: " + getDeptName());
        System.out.println("Period: " + getMonth() + "/" + getYear());
        System.out.println("------------------------------------------");
        System.out.println("EARNINGS:");
        System.out.println("  Basic Pay: " + String.format("%.2f", basicPay));
        System.out.println("  Transport Allowance: " + String.format("%.2f", transportAllowance));
        System.out.println("  Housing Allowance: " + String.format("%.2f", housingAllowance));
        System.out.println("  Overtime Pay: " + String.format("%.2f", overtimePay));
        System.out.println("  Bonus: " + String.format("%.2f", bonus));
        System.out.println("  GROSS SALARY: " + String.format("%.2f", grossSalary));
        System.out.println("------------------------------------------");
        System.out.println("DEDUCTIONS:");
        System.out.println("  RSSB Contribution (5%): " + String.format("%.2f", rssbContribution));
        System.out.println("  PAYE Tax: " + String.format("%.2f", payeTax));
        System.out.println("  Loan Deduction: " + String.format("%.2f", loanDeduction));
        System.out.println("  TOTAL DEDUCTIONS: " + String.format("%.2f", totalDeductions));
        System.out.println("------------------------------------------");
        System.out.println("NET SALARY: " + String.format("%.2f", netSalary));
        System.out.println("==========================================\n");
    }
    
    @Override
    public String toString() {
        return "Payslip{" +
                super.toString() +
                ", payslipNumber='" + payslipNumber + '\'' +
                ", issueDate=" + issueDate +
                '}';
    }
}

