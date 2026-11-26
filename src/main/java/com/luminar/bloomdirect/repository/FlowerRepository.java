package com.luminar.bloomdirect.repository;
import com.luminar.bloomdirect.entity.Flower;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface FlowerRepository extends JpaRepository<Flower, Long> {
    List<Flower> findByStatusOrderByCreatedAtDesc(String status);
List<Flower> findByFarmerFarmerIdOrderByCreatedAtDesc(Long farmerId);
List<Flower> findByNameContainingIgnoreCaseAndStatus(String name, String status);
List<Flower> findByCategoryIgnoreCaseAndStatus(String category, String status);
}
