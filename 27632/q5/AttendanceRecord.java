package q5;

import java.util.Date;

public class AttendanceRecord extends ClassSession {
    private String studentID;
    private String sessionID;
    private String status;
    
    public AttendanceRecord(int id, Date createdDate, Date updatedDate, String institutionName, String code, String address,
                            String departmentName, String departmentHead,
                            String courseName, String courseCode, int credits,
                            String instructorName, String email, String phone,
                            String studentName, String studentIDParam, int age,
                            Date sessionDate, String topic,
                            String studentID, String sessionID, String status) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead,
              courseName, courseCode, credits, instructorName, email, phone, studentName, studentIDParam, age,
              sessionDate, topic);
        if (status == null || (!status.equals("Present") && !status.equals("Absent"))) {
            throw new IllegalArgumentException("Status must be 'Present' or 'Absent'");
        }
        this.studentID = studentID;
        this.sessionID = sessionID;
        this.status = status;
    }
    
    public String getStudentID() {
        return studentID;
    }
    
    public String getSessionID() {
        return sessionID;
    }
    
    public String getStatus() {
        return status;
    }
    
    @Override
    public String toString() {
        return "AttendanceRecord{" +
                super.toString() +
                ", studentID='" + studentID + '\'' +
                ", sessionID='" + sessionID + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}

