package com.p1.halamankopi;

import android.graphics.drawable.Drawable;

public class Category {
    String categoryName ;
    Drawable categoryIcon;

    public Category(String categoryName, Drawable categoryIcon) {
        this.categoryName = categoryName;
        this.categoryIcon = categoryIcon;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public Drawable getCategoryIcon() {
        return categoryIcon;
    }
}
