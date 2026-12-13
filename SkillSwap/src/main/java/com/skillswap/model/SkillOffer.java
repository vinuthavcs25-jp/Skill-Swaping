package com.skillswap.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
public class SkillOffer {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private AppUser owner;
 @Column(nullable=false) private String title;
 @Column(length=1200) private String description;
 private String category;
 private String level;
 private String mode;
 private String exchangeFor;
 private LocalDateTime createdAt=LocalDateTime.now();
 public Long getId(){return id;} public AppUser getOwner(){return owner;} public void setOwner(AppUser v){owner=v;}
 public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public String getLevel(){return level;} public void setLevel(String v){level=v;}
 public String getMode(){return mode;} public void setMode(String v){mode=v;}
 public String getExchangeFor(){return exchangeFor;} public void setExchangeFor(String v){exchangeFor=v;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}
