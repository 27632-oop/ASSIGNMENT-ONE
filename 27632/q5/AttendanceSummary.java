package q5;

import java.util.Date;

public final class AttendanceSummary extends LeaveRequest {
    private Date reportDate;
    private int totalPresent;
    private int totalAbsent;
    
    public AttendanceSummary(int id, Date createdDate, Date updatedDate, String institutionName, String code, String address,
                             String departmentName, String departmentHead,
                             String courseName, String courseCode, int credits,
                             String instructorName, String email, String phone,
                             String studentName, String studentIDParam, int age,
                             Date sessionDate, String topic,
                             String studentID, String sessionID, String status,
                             Date requestDate, String reason, boolean approved,
                             Date reportDate, int totalPresent, int totalAbsent) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead,
              courseName, courseCode, credits, instructorName, email, phone, studentName, studentIDParam, age,
              sessionDate, topic, studentID, sessionID, status, requestDate, reason, approved);
        this.reportDate = reportDate;
        this.totalPresent = totalPresent;
        this.totalAbsent = totalAbsent;
    }
    
    public Date getReportDate() {
        return reportDate;
    }
    
    public int getTotalPresent() {
        return totalPresent;
    }
    
    public int getTotalAbsent() {
        return totalAbsent;
    }
    
    public double generateSummary(int totalSessions) {
        if (totalSessions <= 0) {
            throw new IllegalArgumentException("Total sessions must be greater than 0");
        }
        
        double attendancePercentage = (double) totalPresent / totalSessions * 100;
        
        System.out.println("\n========== ATTENDANCE SUMMARY (27632) ==========");
        System.out.println("Report Date: " + reportDate);
        System.out.println("Total Present: " + totalPresent);
        System.out.println("Total Absent: " + totalAbsent);
        System.out.println("Total Sessions: " + totalSessions);
        System.out.println("Attendance Percentage: " + String.format("%.2f", attendancePercentage) + "%");
        System.out.println("================================================\n");
        
        return attendancePercentage;
    }
    
    @Override
    public String toString() {
        return "AttendanceSummary{" +
                super.toString() +
                ", reportDate=" + reportDate +
                ", totalPresent=" + totalPresent +
                ", totalAbsent=" + totalAbsent +
                '}';
    }
}

