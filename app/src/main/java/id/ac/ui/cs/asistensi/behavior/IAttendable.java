package id.ac.ui.cs.asistensi.behavior;

import id.ac.ui.cs.asistensi.entity.AttendanceStatus;

public interface IAttendable {
    void reportAttendance(AttendanceStatus status, String reason);
}
