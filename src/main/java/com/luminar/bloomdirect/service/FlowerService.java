package com.luminar.bloomdirect.service;

import com.luminar.bloomdirect.entity.Flower;
import com.luminar.bloomdirect.repository.FlowerRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FlowerService {
    private final FlowerRepository flowerRepository;
    public FlowerService(FlowerRepository flowerRepository){this.flowerRepository=flowerRepository;}
    public List<Flower> getAvailableFlowers(){return flowerRepository.findByStatusOrderByCreatedAtDesc("AVAILABLE");}
    public List<Flower> search(String keyword){
        if(keyword==null || keyword.isBlank()) return getAvailableFlowers();
        return flowerRepository.findByNameContainingIgnoreCaseAndStatus(keyword.trim(),"AVAILABLE");
    }
    public List<Flower> byCategory(String category){return flowerRepository.findByCategoryIgnoreCaseAndStatus(category,"AVAILABLE");}
    public Flower get(Long id){return flowerRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Flower not found"));}
    public Flower save(Flower flower){return flowerRepository.save(flower);}
    public List<Flower> farmerFlowers(Long farmerId){return flowerRepository.findByFarmerFarmerIdOrderByCreatedAtDesc(farmerId);}
}
