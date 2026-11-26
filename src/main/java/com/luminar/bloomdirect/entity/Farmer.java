package com.luminar.bloomdirect.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "farmers")
public class Farmer {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long farmerId;
    @Column(nullable = false, length = 100) private String name;
    @Column(nullable = false, unique = true, length = 150) private String email;
    @Column(nullable = false, length = 255) private String password;
    @Column(length = 20) private String phone;
    @Column(nullable = false) private LocalDateTime createdAt = LocalDateTime.now();

    public Long getFarmerId(){return farmerId;} public void setFarmerId(Long v){farmerId=v;}
    public String getName(){return name;} public void setName(String v){name=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getPassword(){return password;} public void setPassword(String v){password=v;}
    public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
}
