package org.example;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Order {

    private String order_id;
    private List<OrderItem> item = new ArrayList<>();
    private Status status;
    private Customer customer;
    private Restaurant restaurant;
    private double price;
    private LocalDateTime createdAt;

    public Order(String order_id, List<OrderItem> item, Customer customer , Restaurant restaurant) {
        this.order_id = order_id;
        this.status = Status.PREPARING;
        this.customer = customer;
        this.restaurant = restaurant;
        this.item = item;
        this.createdAt = LocalDateTime.now();
        for(OrderItem items : item) {
            this.price += items.getPrice();

        }

    }

    public Customer getCustomer() {
        return customer;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void addItem(OrderItem item){
        this.item.add(item);
    }

    public double getPrice() {
        return price;
    }

    public String getOrder_id() {
        return order_id;
    }

    public List<OrderItem> getItem() {
        return item;
    }

    public Status getStatus() {
        return status;
    }
}
