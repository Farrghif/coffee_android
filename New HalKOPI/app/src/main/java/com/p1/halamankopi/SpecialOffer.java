package com.p1.halamankopi;

import android.graphics.drawable.Drawable;

public class SpecialOffer {
    Drawable imgSpecialOffer;
    String discon;
    String description;



    public SpecialOffer(Drawable imgSpecialOffer, String discon, String description) {
        this.imgSpecialOffer = imgSpecialOffer;
        this.discon = discon;
        this.description = description;
    }

    public Drawable getImgSpecialOffer() {
        return imgSpecialOffer;
    }

    public String getDiscon() {
        return discon;
    }

    public String getDescription() {
        return description;
    }
}
