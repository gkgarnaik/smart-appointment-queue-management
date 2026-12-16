package com.gopal.smartappointment;
import jakarta.persistence.*;
@Entity public class Offering { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @Column(nullable=false,unique=true) public String name; public boolean active=true; }
