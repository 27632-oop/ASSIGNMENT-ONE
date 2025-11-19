package q5;

import java.util.Date;
import java.util.Scanner;
import java.text.SimpleDateFormat;

public class AttendanceManagementMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        
        System.out.println("========== ATTENDANCE MANAGEMENT SYSTEM (27632) ==========");
        
        try {
            // Create Student
            System.out.println("\n--- Enter Student Details ---");
            System.out.print("Enter Student ID: ");
            int studentId = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter Student Name: ");
            String studentName = scanner.nextLine();
            
            System.out.print("Enter Student ID Number: ");
            String studentID = scanner.nextLine();
            
            System.out.print("Enter Age: ");
            int age = scanner.nextInt();
            scanner.nextLine();
            
            Date now = new Date();
            Student student = new Student(
                studentId, now, now, "University of Rwanda", "UR001", "Kigali, Rwanda",
                "Computer Science", "Dr. John Head",
                "Object Oriented Programming", "CS201", 3,
                "Prof. Jane Instructor", "jane@university.ac.rw", "1234567890",
                studentName, studentID, age
            );
            
            System.out.println("\n--- Student Created ---");
            System.out.println("27632 - " + student.toString());
            
            // Create AttendanceRecord
            System.out.println("\n--- Enter Attendance Record Details ---");
            System.out.print("Enter Attendance Record ID: ");
            int attendanceId = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter Session ID: ");
            String sessionID = scanner.nextLine();
            
            System.out.print("Enter Status (Present/Absent): ");
            String status = scanner.nextLine();
            
            System.out.print("Enter Session Date (yyyy-MM-dd): ");
            String sessionDateStr = scanner.nextLine();
            Date sessionDate = dateFormat.parse(sessionDateStr);
            
            AttendanceRecord attendanceRecord = new AttendanceRecord(
                attendanceId, now, now, "University of Rwanda", "UR001", "Kigali, Rwanda",
                "Computer Science", "Dr. John Head",
                "Object Oriented Programming", "CS201", 3,
                "Prof. Jane Instructor", "jane@university.ac.rw", "1234567890",
                studentName, studentID, age,
                sessionDate, "Java Inheritance",
                studentID, sessionID, status
            );
            
            System.out.println("\n--- Attendance Record Created ---");
            System.out.println("27632 - " + attendanceRecord.toString());
            
            // Create AttendanceSummary
            System.out.print("Enter Total Present: ");
            int totalPresent = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter Total Absent: ");
            int totalAbsent = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter Total Sessions: ");
            int totalSessions = scanner.nextInt();
            scanner.nextLine();
            
            AttendanceSummary summary = new AttendanceSummary(
                attendanceId, now, now, "University of Rwanda", "UR001", "Kigali, Rwanda",
                "Computer Science", "Dr. John Head",
                "Object Oriented Programming", "CS201", 3,
                "Prof. Jane Instructor", "jane@university.ac.rw", "1234567890",
                studentName, studentID, age,
                sessionDate, "Java Inheritance",
                studentID, sessionID, status,
                new Date(), "Medical leave", true,
                new Date(), totalPresent, totalAbsent
            );
            
            System.out.println("\n--- Attendance Summary Created ---");
            System.out.println("27632 - " + summary.toString());
            summary.generateSummary(totalSessions);
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}

