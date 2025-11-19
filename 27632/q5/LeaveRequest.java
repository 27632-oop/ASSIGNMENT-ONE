package q5;

import java.util.Date;

public class LeaveRequest extends AttendanceRecord {
    private Date requestDate;
    private String reason;
    private boolean approved;
    
    public LeaveRequest(int id, Date createdDate, Date updatedDate, String institutionName, String code, String address,
                        String departmentName, String departmentHead,
                        String courseName, String courseCode, int credits,
                        String instructorName, String email, String phone,
                        String studentName, String studentIDParam, int age,
                        Date sessionDate, String topic,
                        String studentID, String sessionID, String status,
                        Date requestDate, String reason, boolean approved) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead,
              courseName, courseCode, credits, instructorName, email, phone, studentName, studentIDParam, age,
              sessionDate, topic, studentID, sessionID, status);
        if (reason == null || reason.isEmpty()) {
            throw new IllegalArgumentException("Reason cannot be empty");
        }
        this.requestDate = requestDate;
        this.reason = reason;
        this.approved = approved;
    }
    
    public Date getRequestDate() {
        return requestDate;
    }
    
    public String getReason() {
        return reason;
    }
    
    public boolean isApproved() {
        return approved;
    }
    
    @Override
    public String toString() {
        return "LeaveRequest{" +
                super.toString() +
                ", requestDate=" + requestDate +
                ", reason='" + reason + '\'' +
                ", approved=" + approved +
                '}';
    }
}

