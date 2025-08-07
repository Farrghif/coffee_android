package com.p1.halamankopi;

import android.graphics.drawable.Drawable;

public class Coffee {
    String name;
    Double price;
    String topping;
    Double rating;
    String description;
    Drawable img;
    String category;

    public Coffee(String name, Double price, String topping, Double rating, Drawable img, String description, String category) {
        this.name = name;
        this.price = price;
        this.topping = topping;
        this.rating = rating;
        this.img = img;
        this.description = description;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public Double getPrice() {
        return price;
    }

    public String getTopping() {
        return topping;
    }

    public Double getRating() {
        return rating;
    }

    public Drawable getImg() {
        return img;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }
}

