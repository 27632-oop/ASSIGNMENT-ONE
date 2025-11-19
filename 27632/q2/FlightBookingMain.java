package q2;

import java.util.Date;
import java.util.Scanner;
import java.text.SimpleDateFormat;

public class FlightBookingMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        
        System.out.println("========== FLIGHT BOOKING SYSTEM (27632) ==========");
        
        try {
            // Create Flight
            System.out.println("\n--- Enter Flight Details ---");
            System.out.print("Enter Flight ID: ");
            int flightId = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter Flight Number: ");
            String flightNumber = scanner.nextLine();
            
            System.out.print("Enter Departure: ");
            String departure = scanner.nextLine();
            
            System.out.print("Enter Destination: ");
            String destination = scanner.nextLine();
            
            System.out.print("Enter Base Fare: ");
            double baseFare = scanner.nextDouble();
            scanner.nextLine();
            
            Date now = new Date();
            Flight flight = new Flight(
                flightId, now, now, "Kigali International", "KGL", "Kigali",
                "RwandAir", "WB", "contact@rwandair.com",
                flightNumber, departure, destination, baseFare
            );
            
            System.out.println("\n--- Flight Created ---");
            System.out.println("27632 - " + flight.toString());
            
            // Create Booking
            System.out.println("\n--- Enter Booking Details ---");
            System.out.print("Enter Booking ID: ");
            int bookingId = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter Passenger Name: ");
            String passengerName = scanner.nextLine();
            
            System.out.print("Enter Age: ");
            int age = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter Gender (Male/Female/Other): ");
            String gender = scanner.nextLine();
            
            System.out.print("Enter Contact: ");
            String contact = scanner.nextLine();
            
            System.out.print("Enter Seat Number: ");
            String seatNumber = scanner.nextLine();
            
            System.out.print("Enter Travel Class (Economy/Business/First): ");
            String travelClass = scanner.nextLine();
            
            System.out.print("Enter Booking Date (yyyy-MM-dd): ");
            String bookingDateStr = scanner.nextLine();
            Date bookingDate = dateFormat.parse(bookingDateStr);
            
            Booking booking = new Booking(
                bookingId, now, now, "Kigali International", "KGL", "Kigali",
                "RwandAir", "WB", "contact@rwandair.com",
                flightNumber, departure, destination, baseFare,
                "John Pilot", "PIL12345", 10,
                "Jane Crew", "Flight Attendant", "Day",
                passengerName, age, gender, contact,
                bookingDate, seatNumber, travelClass
            );
            
            System.out.println("\n--- Booking Created ---");
            System.out.println("27632 - " + booking.toString());
            
            // Create Ticket
            Ticket ticket = new Ticket(
                bookingId, now, now, "Kigali International", "KGL", "Kigali",
                "RwandAir", "WB", "contact@rwandair.com",
                flightNumber, departure, destination, baseFare,
                "John Pilot", "PIL12345", 10,
                "Jane Crew", "Flight Attendant", "Day",
                passengerName, age, gender, contact,
                bookingDate, seatNumber, travelClass,
                new Date(), "Credit Card", baseFare,
                "TKT" + bookingId, new Date()
            );
            
            System.out.println("\n--- Ticket Created ---");
            System.out.println("27632 - " + ticket.toString());
            ticket.calculateFare();
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}

