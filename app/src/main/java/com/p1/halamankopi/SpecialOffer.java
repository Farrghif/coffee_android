package com.p1.halamankopi;

import android.graphics.drawable.Drawable;

public class SpecialOffer  {
    Drawable image ;
    String text ;
    String type;

    public SpecialOffer(Drawable image, String text, String type) {
        this.image = image;
        this.text = text;
        this.type = type;
    }

    public Drawable getImage() {
        return image;
    }

    public String getText() {
        return text;
    }

    public String getType() {
        return type;
    }
}
