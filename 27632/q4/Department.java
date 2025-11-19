package q4;

import java.util.Date;

public class Department extends Organization {
    private String deptName;
    private String deptCode;
    
    public Department(int id, Date createdDate, Date updatedDate, String orgName, String address, String contactEmail,
                      String deptName, String deptCode) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail);
        if (deptCode == null || deptCode.length() < 3) {
            throw new IllegalArgumentException("Department code must be at least 3 characters");
        }
        if (!deptCode.matches("^[a-zA-Z0-9]+$")) {
            throw new IllegalArgumentException("Department code must be alphanumeric");
        }
        this.deptName = deptName;
        this.deptCode = deptCode;
    }
    
    public String getDeptName() {
        return deptName;
    }
    
    public String getDeptCode() {
        return deptCode;
    }
    
    @Override
    public String toString() {
        return "Department{" +
                super.toString() +
                ", deptName='" + deptName + '\'' +
                ", deptCode='" + deptCode + '\'' +
                '}';
    }
}

