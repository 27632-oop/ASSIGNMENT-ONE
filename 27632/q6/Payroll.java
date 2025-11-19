package q6;

import java.util.Date;

public class Payroll extends Allowance {
    private double grossSalary;
    private double totalDeductions;
    private double netSalary;
    
    public Payroll(int id, Date createdDate, Date updatedDate, String orgName, String orgCode, 
                   String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   String employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, Date startDate, Date endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double rssbContribution, double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus,
                   double grossSalary, double totalDeductions, double netSalary) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName,
              employeeID, fullName, position, baseSalary, rssbRegistered, month, year, startDate, endDate,
              basicPay, transportAllowance, housingAllowance, rssbContribution, payeTax, loanDeduction,
              overtimeHours, overtimeRate, bonus);
        this.grossSalary = grossSalary;
        this.totalDeductions = totalDeductions;
        this.netSalary = netSalary;
    }
    
    public double getGrossSalary() {
        return grossSalary;
    }
    
    public double getTotalDeductions() {
        return totalDeductions;
    }
    
    public double getNetSalary() {
        return netSalary;
    }
    
    @Override
    public String toString() {
        return "Payroll{" +
                super.toString() +
                ", grossSalary=" + grossSalary +
                ", totalDeductions=" + totalDeductions +
                ", netSalary=" + netSalary +
                '}';
    }
}

