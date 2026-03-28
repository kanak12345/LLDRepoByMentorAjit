package org.example;

public class DeliveryPartner {
    private String name;
    private String phone;
    private String id;
    private Location location;
    private DeliveryPartnerStatus status;
    private Order order;

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public DeliveryPartner(String name, String phone, String id, Location location) {
        this.name = name;
        this.phone = phone;
        this.id = id;
        this.location = location;
        this.status = DeliveryPartnerStatus.IDLE;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getId() {
        return id;
    }

    public Location getLocation() {
        return location;
    }

    public DeliveryPartnerStatus getStatus() {
        return status;
    }
    public void setStatus(DeliveryPartnerStatus status) {
        this.status = status;
    }

    public void setLocation(Location location) {
        this.location = location;
    }
}
