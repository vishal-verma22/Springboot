package com.p4.main.service;

import org.springframework.stereotype.Service;

@Service
public class P4_OrderService {

    public void placeOrder(String itemName) {
        System.out.println("Order Placed Successfully");
    }

    public void cancelOrder() {
        System.out.println("Order Cancelled Successfully");
    }

    public void updateOrder() {
        System.out.println("Order Updated Successfully");
    }

    public void trackOrder() {
        System.out.println("Tracking Order...");
    }

}