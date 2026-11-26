package com.luminar.bloomdirect.repository;
import com.luminar.bloomdirect.entity.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface CustomerOrderRepository extends JpaRepository<CustomerOrder, Long> {
    Optional<CustomerOrder> findByOrderIdAndPhone(Long orderId, String phone);
List<CustomerOrder> findAllByOrderByOrderDateDesc();
}
