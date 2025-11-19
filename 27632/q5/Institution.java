package q5;

import java.util.Date;

public class Institution extends Entity {
    private String institutionName;
    private String code;
    private String address;
    
    public Institution(int id, Date createdDate, Date updatedDate, String institutionName, String code, String address) {
        super(id, createdDate, updatedDate);
        if (code == null || code.length() < 3) {
            throw new IllegalArgumentException("Code must be at least 3 characters");
        }
        this.institutionName = institutionName;
        this.code = code;
        this.address = address;
    }
    
    public String getInstitutionName() {
        return institutionName;
    }
    
    public String getCode() {
        return code;
    }
    
    public String getAddress() {
        return address;
    }
    
    @Override
    public String toString() {
        return "Institution{" +
                super.toString() +
                ", institutionName='" + institutionName + '\'' +
                ", code='" + code + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}

