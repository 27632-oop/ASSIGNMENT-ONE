package q2;

import java.util.Date;

public final class Ticket extends Payment {
    private String ticketNumber;
    private Date issueDate;
    
    public Ticket(int id, Date createdDate, Date updatedDate, String airportName, String code, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare,
                  String pilotName, String licenseNumber, int experienceYears,
                  String crewName, String role, String shift,
                  String passengerName, int age, String gender, String contact,
                  Date bookingDate, String seatNumber, String travelClass,
                  Date paymentDate, String paymentMethod, double amountPaid,
                  String ticketNumber, Date issueDate) {
        super(id, createdDate, updatedDate, airportName, code, location, airlineName, airlineCode, contactEmail,
              flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears,
              crewName, role, shift, passengerName, age, gender, contact, bookingDate, seatNumber, travelClass,
              paymentDate, paymentMethod, amountPaid);
        this.ticketNumber = ticketNumber;
        this.issueDate = issueDate;
    }
    
    public String getTicketNumber() {
        return ticketNumber;
    }
    
    public Date getIssueDate() {
        return issueDate;
    }
    
    public double calculateFare() {
        double baseFare = getBaseFare();
        double taxes = baseFare * 0.15; // 15% tax
        double discounts = 0.0;
        
        // Apply discounts based on travel class
        if (getTravelClass().equals("Business")) {
            discounts = baseFare * 0.10; // 10% discount
        } else if (getTravelClass().equals("First")) {
            discounts = baseFare * 0.15; // 15% discount
        }
        
        double finalFare = baseFare + taxes - discounts;
        
        System.out.println("\n========== FARE CALCULATION (27632) ==========");
        System.out.println("Base Fare: " + baseFare);
        System.out.println("Taxes (15%): " + taxes);
        System.out.println("Discounts: " + discounts);
        System.out.println("Final Fare: " + finalFare);
        System.out.println("==============================================\n");
        
        return finalFare;
    }
    
    @Override
    public String toString() {
        return "Ticket{" +
                super.toString() +
                ", ticketNumber='" + ticketNumber + '\'' +
                ", issueDate=" + issueDate +
                '}';
    }
}

