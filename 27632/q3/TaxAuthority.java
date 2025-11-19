package q3;

import java.util.Date;

public class TaxAuthority extends Entity {
    private String authorityName;
    private String region;
    private String email;
    
    public TaxAuthority(int id, Date createdDate, Date updatedDate, String authorityName, String region, String email) {
        super(id, createdDate, updatedDate);
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new IllegalArgumentException("Invalid email format");
        }
        this.authorityName = authorityName;
        this.region = region;
        this.email = email;
    }
    
    public String getAuthorityName() {
        return authorityName;
    }
    
    public String getRegion() {
        return region;
    }
    
    public String getEmail() {
        return email;
    }
    
    @Override
    public String toString() {
        return "TaxAuthority{" +
                super.toString() +
                ", authorityName='" + authorityName + '\'' +
                ", region='" + region + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}

