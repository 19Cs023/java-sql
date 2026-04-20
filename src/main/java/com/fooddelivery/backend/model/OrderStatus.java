package com.fooddelivery.backend.model;
import jakarta.persistence.*;

public enum OrderStatus {
    NOT_PROCESSED("Not processed"), PROCESSING("Processing"), SHIPPED("Shipped"), DELIVERED("Delivered"), CANCELLED("Cancelled");
    private final String value;
    OrderStatus(String value) { this.value = value; }
    public String getValue() { return value; }
}
