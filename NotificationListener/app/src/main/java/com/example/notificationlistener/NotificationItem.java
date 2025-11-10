package com.example.notificationlistener;

public class NotificationItem {
    private String title;
    private String text;
    private String packageName;

    public NotificationItem(String title, String text, String packageName) {
        this.title = title;
        this.text = text;
        this.packageName = packageName;
    }

    public String getTitle() { return title; }
    public String getText() { return text; }
    public String getPackageName() { return packageName; }
}
