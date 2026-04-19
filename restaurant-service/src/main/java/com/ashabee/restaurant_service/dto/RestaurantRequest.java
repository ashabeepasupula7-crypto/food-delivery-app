package com.ashabee.restaurant_service.dto;

public class RestaurantRequest {

    private String name;
    private String location;
    private String cuisine;
    private double rating;

    // ✅ GETTERS
    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getCuisine() {
        return cuisine;
    }

    public double getRating() {
        return rating;
    }

    // ✅ SETTERS
    public void setName(String name) {
        this.name = name;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setCuisine(String cuisine) {
        this.cuisine = cuisine;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }
}