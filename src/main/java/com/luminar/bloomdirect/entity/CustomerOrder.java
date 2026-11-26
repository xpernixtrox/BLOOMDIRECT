package com.luminar.bloomdirect.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="customer_orders")
public class CustomerOrder {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long orderId;
    @Column(nullable=false, length=100) private String customerName;
    @Column(nullable=false, length=20) private String phone;
    @Column(nullable=false, length=180) private String email;
    @Column(nullable=false, length=500) private String deliveryAddress;
    @Column(nullable=false, precision=10, scale=2) private BigDecimal totalAmount;
    @Column(nullable=false, length=30) private String status = "PLACED";
    @Column(nullable=false) private LocalDateTime orderDate = LocalDateTime.now();

    public Long getOrderId(){return orderId;} public void setOrderId(Long v){orderId=v;}
    public String getCustomerName(){return customerName;} public void setCustomerName(String v){customerName=v;}
    public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getDeliveryAddress(){return deliveryAddress;} public void setDeliveryAddress(String v){deliveryAddress=v;}
    public BigDecimal getTotalAmount(){return totalAmount;} public void setTotalAmount(BigDecimal v){totalAmount=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;}
    public LocalDateTime getOrderDate(){return orderDate;} public void setOrderDate(LocalDateTime v){orderDate=v;}
}
