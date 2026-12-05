package edu.cwi.data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Order {

    // Fields
    private int id;
    private int userId;
    private LocalDateTime orderDate;
    private BigDecimal totalAmount;

    // Default constructor
    public Order() {
    }

    // Parameterized constructor
    public Order(int id, int userId, LocalDateTime orderDate,
                 BigDecimal totalAmount) {

        this.id = id;
        this.userId = userId;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
    }

    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }
}