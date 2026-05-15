package com.training.org;

public class StoreOrder implements Order {

    private int orderId;
    private String productName;
    private double amount;
    private String storeLocation;
    private String status;

    // Constructor
    public StoreOrder(int orderId, String productName, double amount, String storeLocation) {
        this.orderId = orderId;
        this.productName = productName;
        this.amount = amount;
        this.storeLocation = storeLocation;
        this.status = "Created";
    }

    @Override
    public void placeOrder() {
        status = "Placed";
        System.out.println("Store Order Placed Successfully");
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
        System.out.println("Store Order Cancelled Successfully");
    }

    public int getOrderId() {
        return orderId;
    }
}