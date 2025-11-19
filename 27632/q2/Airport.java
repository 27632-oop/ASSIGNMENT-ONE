package q2;

import java.util.Date;

/**
 * Airport class extends Entity
 * Project: IRAKOZE_TESSY
 * Student ID: 27632
 */
public class Airport extends Entity {
    private String airportName;
    private String code;
    private String location;
    
    public Airport(int id, Date createdDate, Date updatedDate, String airportName, String code, String location) {
        super(id, createdDate, updatedDate);
        if (code == null || !code.matches("^[A-Z]{3}$")) {
            throw new IllegalArgumentException("Airport code must be exactly 3 uppercase letters");
        }
        this.airportName = airportName;
        this.code = code;
        this.location = location;
    }
    
    public String getAirportName() {
        return airportName;
    }
    
    public String getCode() {
        return code;
    }
    
    public String getLocation() {
        return location;
    }
    
    @Override
    public String toString() {
        return "Airport{" +
                super.toString() +
                ", airportName='" + airportName + '\'' +
                ", code='" + code + '\'' +
                ", location='" + location + '\'' +
                '}';
    }
}

