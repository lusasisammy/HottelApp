package com.example.kenya29614_modulec2;

public class Hotel {
    private String id;
    private String name;
    private double rating;
    private String description;
    private double price;
    private String imageUrl;

    public Hotel(String id, String name, double rating, String description, double price, String imageUrl) {
        this.id = id;
        this.name = name;
        this.rating = rating;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getRating() { return rating; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public String getImageUrl() { return imageUrl; }

    public String getRatingText() {
        if (rating >= 4.8) {
            return "Excellent";
        } else if (rating >= 4.5) {
            return "Very Good";
        } else {
            return "Good";
        }
    }
}