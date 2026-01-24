package com.tpipay.hrportal;



public class HolidayModel {

    private String holiday_name;
    private String holiday_date;
    private String holiday_type;

    public String getHolidayName() {
        return holiday_name;
    }

    public String getHolidayType() {
        return holiday_type;
    }

    public String getHoliday_name() {
        return holiday_name;
    }

    public void setHoliday_name(String holiday_name) {
        this.holiday_name = holiday_name;
    }

    public String getHoliday_date() {
        return holiday_date;
    }

    public void setHoliday_date(String holiday_date) {
        this.holiday_date = holiday_date;
    }

    public String getHoliday_type() {
        return holiday_type;
    }

    public void setHoliday_type(String holiday_type) {
        this.holiday_type = holiday_type;
    }

    public String getDate() {
        return holiday_date.substring(0, 10);
    }

    public String getDay() {
        return "--"; // optional (can compute later)
    }
}
