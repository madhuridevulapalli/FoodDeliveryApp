package com.tap.model;

import java.sql.Timestamp;

public class order {

    private int orderId;
    private int userId;
    private int RestaurantId;
    private Timestamp orderDate;
    private double totalAmount;
    private String status;
    private String paymentMethod;

    
    public order() {

    }


    public order(int orderId,
                 int userId,
                 int RestaurantId,
                 Timestamp orderDate,
                 double totalAmount,
                 String status,
                 String paymentMethod) {

        this.orderId = orderId;
        this.userId = userId;
        this.RestaurantId = RestaurantId;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
        this.status = status;
        this.paymentMethod = paymentMethod;
    }


    public order(int userId,
                 int RestaurantId,
                 Timestamp orderDate,
                 double totalAmount,
                 String status,
                 String paymentMethod) {

        this.userId = userId;
        this.RestaurantId = RestaurantId;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
        this.status = status;
        this.paymentMethod = paymentMethod;
    }


    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getRestaurantId() {
        return RestaurantId;
    }

    public void setRestaurantId(int RestaurantId) {
        this.RestaurantId = RestaurantId;
    }

    public Timestamp getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Timestamp orderDate) {
        this.orderDate = orderDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }


    @Override
    public String toString() {

        return "order [orderId=" + orderId +
                ", userId=" + userId +
                ", RestaurantId=" + RestaurantId +
                ", orderDate=" + orderDate +
                ", totalAmount=" + totalAmount +
                ", status=" + status +
                ", paymentMethod=" + paymentMethod +
                "]";
    }
}