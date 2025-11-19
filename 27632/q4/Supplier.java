package q4;

import java.util.Date;

public class Supplier extends Department {
    private String supplierName;
    private String supplierTIN;
    private String contact;
    
    public Supplier(int id, Date createdDate, Date updatedDate, String orgName, String address, String contactEmail,
                    String deptName, String deptCode,
                    String supplierName, String supplierTIN, String contact) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode);
        if (supplierTIN == null || !supplierTIN.matches("\\d{9}")) {
            throw new IllegalArgumentException("Supplier TIN must be exactly 9 digits");
        }
        if (contact == null || !contact.matches("\\d{10}")) {
            throw new IllegalArgumentException("Contact must be exactly 10 digits");
        }
        this.supplierName = supplierName;
        this.supplierTIN = supplierTIN;
        this.contact = contact;
    }
    
    public String getSupplierName() {
        return supplierName;
    }
    
    public String getSupplierTIN() {
        return supplierTIN;
    }
    
    public String getContact() {
        return contact;
    }
    
    @Override
    public String toString() {
        return "Supplier{" +
                super.toString() +
                ", supplierName='" + supplierName + '\'' +
                ", supplierTIN='" + supplierTIN + '\'' +
                ", contact='" + contact + '\'' +
                '}';
    }
}

