package com.tpipay.hrportal;

public class AttendanceItem {
    private String attendance_date;
    private String status;
    private String in_time;

    public void setStatus(String status) {
        this.status = status;
    }

    public void setAttendance_date(String attendance_date) {
        this.attendance_date = attendance_date;
    }

    public void setIn_time(String in_time) {
        this.in_time = in_time;
    }

    public void setOut_time(String out_time) {
        this.out_time = out_time;
    }

    private String out_time;

    public String getAttendance_date() { return attendance_date; }
    public String getStatus() { return status; }
    public String getIn_time() { return in_time; }
    public String getOut_time() { return out_time; }
}

