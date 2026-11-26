package com.luminar.bloomdirect.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "flowers")
public class Flower {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long flowerId;
    @Column(nullable=false, length=120) private String name;
    @Column(nullable=false, length=60) private String category;
    @Column(length=1000) private String description;
    @Column(nullable=false, precision=10, scale=2) private BigDecimal price;
    @Column(nullable=false) private Integer stock;
    @Column(length=500) private String imageUrl;
    @Column(length=500) private String image2Url;
    @Column(length=500) private String image3Url;
    @Column(length=500) private String image4Url;
    @Column(nullable=false, length=20) private String status = "AVAILABLE";
    @Column(nullable=false) private LocalDateTime createdAt = LocalDateTime.now();
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="farmer_id", nullable=false)
    private Farmer farmer;

    public Long getFlowerId(){return flowerId;} public void setFlowerId(Long v){flowerId=v;}
    public String getName(){return name;} public void setName(String v){name=v;}
    public String getCategory(){return category;} public void setCategory(String v){category=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;}
    public Integer getStock(){return stock;} public void setStock(Integer v){stock=v;}
    public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;}
    public String getImage2Url(){return image2Url;} public void setImage2Url(String v){image2Url=v;}
    public String getImage3Url(){return image3Url;} public void setImage3Url(String v){image3Url=v;}
    public String getImage4Url(){return image4Url;} public void setImage4Url(String v){image4Url=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
    public Farmer getFarmer(){return farmer;} public void setFarmer(Farmer v){farmer=v;}
}
