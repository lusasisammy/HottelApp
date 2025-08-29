package com.example.kenya29614_modulec2;

public class User {
    private String id;
    private String name;
    private String email;
    private int favorites;
    private int posts;
    private int messages;

    public User(String id, String name, String email, int favorites, int posts, int messages) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.favorites = favorites;
        this.posts = posts;
        this.messages = messages;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getFavorites() { return favorites; }
    public int getPosts() { return posts; }
    public int getMessages() { return messages; }
}