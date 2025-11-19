package q2;

import java.util.Date;

public class Pilot extends Flight {
    private String pilotName;
    private String licenseNumber;
    private int experienceYears;
    
    public Pilot(int id, Date createdDate, Date updatedDate, String airportName, String code, String location,
                 String airlineName, String airlineCode, String contactEmail,
                 String flightNumber, String departure, String destination, double baseFare,
                 String pilotName, String licenseNumber, int experienceYears) {
        super(id, createdDate, updatedDate, airportName, code, location, airlineName, airlineCode, contactEmail,
              flightNumber, departure, destination, baseFare);
        if (licenseNumber == null || licenseNumber.isEmpty()) {
            throw new IllegalArgumentException("License number cannot be empty");
        }
        if (experienceYears < 2) {
            throw new IllegalArgumentException("Experience years must be at least 2");
        }
        this.pilotName = pilotName;
        this.licenseNumber = licenseNumber;
        this.experienceYears = experienceYears;
    }
    
    public String getPilotName() {
        return pilotName;
    }
    
    public String getLicenseNumber() {
        return licenseNumber;
    }
    
    public int getExperienceYears() {
        return experienceYears;
    }
    
    @Override
    public String toString() {
        return "Pilot{" +
                super.toString() +
                ", pilotName='" + pilotName + '\'' +
                ", licenseNumber='" + licenseNumber + '\'' +
                ", experienceYears=" + experienceYears +
                '}';
    }
}

