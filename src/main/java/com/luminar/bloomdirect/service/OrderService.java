package com.luminar.bloomdirect.service;

import com.luminar.bloomdirect.entity.*;
import com.luminar.bloomdirect.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.*;

@Service
public class OrderService {
    private final CustomerOrderRepository orderRepository;
    private final OrderItemRepository itemRepository;
    private final FlowerRepository flowerRepository;
    public OrderService(CustomerOrderRepository o, OrderItemRepository i, FlowerRepository f){
        orderRepository=o; itemRepository=i; flowerRepository=f;
    }
    @Transactional
    public CustomerOrder placeOrder(CustomerOrder order, Map<Long,Integer> cart){
        if(cart==null || cart.isEmpty()) throw new IllegalArgumentException("Your cart is empty");
        BigDecimal total=BigDecimal.ZERO;
        List<Flower> flowers=new ArrayList<>();
        for(var entry:cart.entrySet()){
            Flower flower=flowerRepository.findById(entry.getKey()).orElseThrow();
            int qty=entry.getValue();
            if(qty<1 || flower.getStock()<qty || !"AVAILABLE".equals(flower.getStatus()))
                throw new IllegalArgumentException("Insufficient stock for "+flower.getName());
            total=total.add(flower.getPrice().multiply(BigDecimal.valueOf(qty)));
            flowers.add(flower);
        }
        order.setTotalAmount(total);
        order.setStatus("PLACED");
        CustomerOrder saved=orderRepository.save(order);
        for(int n=0;n<flowers.size();n++){
            Flower flower=flowers.get(n); int qty=cart.get(flower.getFlowerId());
            OrderItem item=new OrderItem(); item.setOrder(saved); item.setFlower(flower);
            item.setQuantity(qty); item.setUnitPrice(flower.getPrice()); itemRepository.save(item);
            flower.setStock(flower.getStock()-qty);
            if(flower.getStock()==0) flower.setStatus("OUT_OF_STOCK");
            flowerRepository.save(flower);
        }
        return saved;
    }
    public Optional<CustomerOrder> track(Long id,String phone){return orderRepository.findByOrderIdAndPhone(id,phone);}
    public List<CustomerOrder> allOrders(){return orderRepository.findAllByOrderByOrderDateDesc();}
    public List<OrderItem> items(Long orderId){return itemRepository.findByOrderOrderId(orderId);}
    public CustomerOrder getOrder(Long id){return orderRepository.findById(id).orElseThrow();}
    public void updateStatus(Long id,String status){CustomerOrder o=getOrder(id);o.setStatus(status);orderRepository.save(o);}
}
