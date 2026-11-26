package com.luminar.bloomdirect.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name="order_items")
public class OrderItem {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long orderItemId;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="order_id", nullable=false)
    private CustomerOrder order;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="flower_id", nullable=false)
    private Flower flower;
    @Column(nullable=false) private Integer quantity;
    @Column(nullable=false, precision=10, scale=2) private BigDecimal unitPrice;

    public Long getOrderItemId(){return orderItemId;} public void setOrderItemId(Long v){orderItemId=v;}
    public CustomerOrder getOrder(){return order;} public void setOrder(CustomerOrder v){order=v;}
    public Flower getFlower(){return flower;} public void setFlower(Flower v){flower=v;}
    public Integer getQuantity(){return quantity;} public void setQuantity(Integer v){quantity=v;}
    public BigDecimal getUnitPrice(){return unitPrice;} public void setUnitPrice(BigDecimal v){unitPrice=v;}
}
