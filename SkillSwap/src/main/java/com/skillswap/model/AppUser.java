package com.skillswap.model;
import jakarta.persistence.*;
@Entity @Table(name="app_users")
public class AppUser {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false, unique=true) private String email;
 @Column(nullable=false) private String password;
 @Column(nullable=false) private String fullName;
 private String headline;
 private String interests;
 private String offeredSkills;
 private String learningGoals;
 private String location;
 public Long getId(){return id;} public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPassword(){return password;} public void setPassword(String v){password=v;}
 public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
 public String getHeadline(){return headline;} public void setHeadline(String v){headline=v;}
 public String getInterests(){return interests;} public void setInterests(String v){interests=v;}
 public String getOfferedSkills(){return offeredSkills;} public void setOfferedSkills(String v){offeredSkills=v;}
 public String getLearningGoals(){return learningGoals;} public void setLearningGoals(String v){learningGoals=v;}
 public String getLocation(){return location;} public void setLocation(String v){location=v;}
}
