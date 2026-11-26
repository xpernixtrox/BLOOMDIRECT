package com.luminar.bloomdirect.repository;
import com.luminar.bloomdirect.entity.Farmer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface FarmerRepository extends JpaRepository<Farmer, Long> {
    Optional<Farmer> findByEmail(String email);
}
