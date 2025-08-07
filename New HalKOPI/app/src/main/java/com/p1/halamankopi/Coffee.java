package com.p1.halamankopi;

import android.graphics.drawable.Drawable;


public class Coffee {

    public static Coffee selectedCoffee;
    String name;
    Double price;
    Double rating;
    String topping;
    Drawable image;
    String description;
    String category;

    public Coffee(String name, Double price, Double rating, String topping, Drawable image, String description, String category) {
        this.name = name;
        this.price = price;
        this.rating = rating;
        this.topping = topping;
        this.image = image;
        this.description = description;
        this.category = category;
    }


    public String getName() {
        return name;
    }

    public Double getPrice() {
        return price;
    }

    public Double getRating() {
        return rating;
    }

    public String getTopping() {
        return topping;
    }

    public Drawable getImage() {
        return image;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }
}
