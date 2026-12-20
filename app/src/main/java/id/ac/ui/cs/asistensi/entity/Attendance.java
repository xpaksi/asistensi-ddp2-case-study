package id.ac.ui.cs.asistensi.entity;

public class Attendance {
    private AttendanceStatus status;
    private String reason;
    
    public Attendance(AttendanceStatus status, String reason){
        this.status = status;
        this.reason = reason;
    }

    public AttendanceStatus getStatus() {
        return status;
    }

    public String getReason() {
        return reason;
    }
}