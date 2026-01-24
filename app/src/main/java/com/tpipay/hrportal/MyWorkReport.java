package com.tpipay.hrportal;

public class MyWorkReport {
    public int id;
    public String report_date;
    public String tasks_done;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getReport_date() {
        return report_date;
    }

    public void setReport_date(String report_date) {
        this.report_date = report_date;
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

    public String getProject_name() {
        return project_name;
    }

    public void setProject_name(String project_name) {
        this.project_name = project_name;
    }

    public String issues;
    public String next_plan;
    public String project_name;
}

