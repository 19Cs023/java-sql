package com.fooddelivery.backend.model;
import jakarta.persistence.*;

@Embeddable
public class DeliveryAddress {
    @Column(nullable = false) private String street;
    @Column(nullable = false) private String city;
    @Column(nullable = false) private String pincode;

    public DeliveryAddress() {}
    public String getStreet() { return street; } public void setStreet(String street) { this.street = street; }
    public String getCity() { return city; } public void setCity(String city) { this.city = city; }
    public String getPincode() { return pincode; } public void setPincode(String pincode) { this.pincode = pincode; }
}
