package com.example.retrofit;

public class Post {
    public int userId;
    public int id;
    public String title;
    public String body;

    @Override
    public String toString() {
        return "Post ID: " + id + "\nTitle: " + title + "\nBody: " + body + "\n";
    }
}
