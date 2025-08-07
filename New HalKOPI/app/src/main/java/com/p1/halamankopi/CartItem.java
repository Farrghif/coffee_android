package com.p1.halamankopi;

import java.util.ArrayList;
import java.util.List;

public class CartItem {

    public static List<CartItem> myCart = new ArrayList<>();
    Coffee coffee;
    Integer quantity;
    String size;

    public CartItem(Coffee coffee, Integer quantity, String size) {
        this.coffee = coffee;
        this.quantity = quantity;
        this.size = size;


    }

    public Coffee getCoffee() {
        return coffee;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public String getSize() {
        return size;
    }
}
