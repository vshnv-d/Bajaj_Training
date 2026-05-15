package com.training.org;

public class OnlineOrder implements Order {

    private int orderId;
    private String productName;
    private double amount;
    private String deliveryAddress;
    private String status;

    // Constructor
    public OnlineOrder(int orderId, String productName, double amount, String deliveryAddress) {
        this.orderId = orderId;
        this.productName = productName;
        this.amount = amount;
        this.deliveryAddress = deliveryAddress;
        this.status = "Created";
    }

    @Override
    public void placeOrder() {
        status = "Placed";
        System.out.println("Online Order Placed Successfully");
    }

    @Override
    public void cancelOrder(int orderId) throws InvalidOrderException {
        if (this.orderId != orderId) {
            throw new InvalidOrderException("Order ID not found");
        }
        if (status.equals("Cancelled")) {
            throw new InvalidOrderException("Order already cancelled");
        }
        status = "Cancelled";
        System.out.println("Online Order Cancelled Successfully");
    }

    // Getter (optional for debugging)
    public int getOrderId() {
        return orderId;
    }
}