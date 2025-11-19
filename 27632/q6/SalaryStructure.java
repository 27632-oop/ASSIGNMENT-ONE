package q6;

import java.util.Date;

public class SalaryStructure extends PayrollPeriod {
    private double basicPay;
    private double transportAllowance;
    private double housingAllowance;
    
    public SalaryStructure(int id, Date createdDate, Date updatedDate, String orgName, String orgCode, 
                           String rssbNumber, String contactEmail,
                           String deptName, String deptCode, String managerName,
                           String employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                           int month, int year, Date startDate, Date endDate,
                           double basicPay, double transportAllowance, double housingAllowance) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName,
              employeeID, fullName, position, baseSalary, rssbRegistered, month, year, startDate, endDate);
        if (basicPay < 0) {
            throw new IllegalArgumentException("Basic pay must be greater than or equal to 0");
        }
        if (transportAllowance < 0) {
            throw new IllegalArgumentException("Transport allowance must be greater than or equal to 0");
        }
        if (housingAllowance < 0) {
            throw new IllegalArgumentException("Housing allowance must be greater than or equal to 0");
        }
        this.basicPay = basicPay;
        this.transportAllowance = transportAllowance;
        this.housingAllowance = housingAllowance;
    }
    
    public double getBasicPay() {
        return basicPay;
    }
    
    public double getTransportAllowance() {
        return transportAllowance;
    }
    
    public double getHousingAllowance() {
        return housingAllowance;
    }
    
    @Override
    public String toString() {
        return "SalaryStructure{" +
                super.toString() +
                ", basicPay=" + basicPay +
                ", transportAllowance=" + transportAllowance +
                ", housingAllowance=" + housingAllowance +
                '}';
    }
}

