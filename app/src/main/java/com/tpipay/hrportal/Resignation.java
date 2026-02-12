package com.tpipay.hrportal;

public class Resignation {
    public int id;
    public String employee_name;
    public String department;
    public String designation;
    public String email;
    public String resignation_date;
    public String last_working_date;
    public String notice_period;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmployee_name() {
        return employee_name;
    }

    public void setEmployee_name(String employee_name) {
        this.employee_name = employee_name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getResignation_date() {
        return resignation_date;
    }

    public void setResignation_date(String resignation_date) {
        this.resignation_date = resignation_date;
    }

    public String getLast_working_date() {
        return last_working_date;
    }

    public void setLast_working_date(String last_working_date) {
        this.last_working_date = last_working_date;
    }

    public String getNotice_period() {
        return notice_period;
    }

    public void setNotice_period(String notice_period) {
        this.notice_period = notice_period;
    }

    public String getManager_name() {
        return manager_name;
    }

    public void setManager_name(String manager_name) {
        this.manager_name = manager_name;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getHandover_details() {
        return handover_details;
    }

    public void setHandover_details(String handover_details) {
        this.handover_details = handover_details;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCreated_at() {
        return created_at;
    }

    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }

    public String manager_name;
    public String reason;
    public String handover_details;
    public String status;
    public String created_at;
}

