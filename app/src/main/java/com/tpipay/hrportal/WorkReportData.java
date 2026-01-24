package com.tpipay.hrportal;

public class WorkReportData {
    public int id;
    public int user_id;
    public String report_date;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public String getReport_date() {
        return report_date;
    }

    public void setReport_date(String report_date) {
        this.report_date = report_date;
    }

    public String getProject_name() {
        return project_name;
    }

    public void setProject_name(String project_name) {
        this.project_name = project_name;
    }

    public String getTasks_done() {
        return tasks_done;
    }

    public void setTasks_done(String tasks_done) {
        this.tasks_done = tasks_done;
    }

    public String getIssues() {
        return issues;
    }

    public void setIssues(String issues) {
        this.issues = issues;
    }

    public String getNext_plan() {
        return next_plan;
    }

    public void setNext_plan(String next_plan) {
        this.next_plan = next_plan;
    }

    public String project_name;
    public String tasks_done;
    public String issues;
    public String next_plan;
}

