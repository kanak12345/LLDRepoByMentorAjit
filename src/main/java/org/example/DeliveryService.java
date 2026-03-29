package org.example;


import java.util.List;
import java.util.Map;

public class DeliveryService {
    Map<String,DeliveryPartner> deliveryPartners;
    Map<String,Order> activeOrder;

    public void assignOrder(Order order){
        for(DeliveryPartner deliveryPartner : deliveryPartners.values()){
            if(deliveryPartner.getStatus() == DeliveryPartnerStatus.IDLE){
                order.setStatus(Status.PICKED_UP);
                deliveryPartner.setOrder(order);
                deliveryPartner.setStatus(DeliveryPartnerStatus.DELEVERING_ORDER);
                activeOrder.put(order.getOrder_id(), order);
                break;
            }
        }
        System.out.println("No Partner Found");
    }
    public void updateLocation(String partnerId , Location location) {
        DeliveryPartner partner = deliveryPartners.get(partnerId);
        if(partner != null) {
            partner.setLocation(location);
        }
    }
    public void updateStatus(String partnerId, DeliveryPartnerStatus status) {
        DeliveryPartner partner = deliveryPartners.get(partnerId);
        if (partner != null) {
            partner.setStatus(status);
            if (status == DeliveryPartnerStatus.IDLE) {
                // partner finished delivery, remove order
                activeOrders.remove(partner.getCurrentOrder().getOrderId());
                partner.setCurrentOrder(null);

            }
        }
    }

}
