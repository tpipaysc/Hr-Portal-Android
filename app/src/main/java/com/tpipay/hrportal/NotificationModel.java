package com.tpipay.hrportal;

public class NotificationModel {
    private String title;
    private String description;
    private String time;
    private String badgeCount;
    private int iconRes;

    public NotificationModel(String title, String description, String time, String badgeCount, int iconRes) {
        this.title = title;
        this.description = description;
        this.time = time;
        this.badgeCount = badgeCount;
        this.iconRes = iconRes;
    }

    // Getters
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getTime() { return time; }
    public String getBadgeCount() { return badgeCount; }
    public int getIconRes() { return iconRes; }
}
