package org.example;

public class OrderItem {
    private String foodName;
    private int quantity;
    private double price;

    public OrderItem(String foodName, int quantity , int price) {
        this.foodName = foodName;
        this.quantity = quantity;
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getFoodName() {
        return foodName;
    }

    public double getPrice() {
        return price;
    }
}
