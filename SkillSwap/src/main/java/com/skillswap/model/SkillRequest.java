package com.skillswap.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
public class SkillRequest {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private AppUser requester;
 @ManyToOne(optional=false) private SkillOffer offer;
 @Column(length=1000) private String message;
 @Column(nullable=false) private String status="PENDING";
 private LocalDateTime createdAt=LocalDateTime.now();
 public Long getId(){return id;} public AppUser getRequester(){return requester;} public void setRequester(AppUser v){requester=v;}
 public SkillOffer getOffer(){return offer;} public void setOffer(SkillOffer v){offer=v;}
 public String getMessage(){return message;} public void setMessage(String v){message=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}
