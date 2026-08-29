package com.example;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<String> items = new ArrayList<>();
    private String discountcode;

    public void addItem(String item) {
        items.add(item);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public String getDiscountcode() {
        return discountcode;
    }

    public void setDiscountcode(String discountcode) {
        this.discountcode = discountcode;
    }

    public String[] getItemsArray() {
        return items.toArray(new String[0]);
    }

    public void removeItem(String item) {
        items.remove(item);
    }

    public int getItemCount() {
        return items.size();
    }
}
