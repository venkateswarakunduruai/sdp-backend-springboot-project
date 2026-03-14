package com.klef.fsad.sdp.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="customer_table")
public class Customer 
{
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int id;
   @Column(nullable = false,length = 50)
   private String name;
   @Column(nullable = false,length = 50)
   private String gender;
   @Column(nullable = false,length = 50,unique = true)
   private String email;
   @Column(nullable = false,length = 50,unique = true)
   private String username;
   @Column(nullable = false,length = 50)
   private String password;
   @Column(nullable = false,length = 20,unique = true)
   private String contact;
   @Column(nullable = false,length = 100)
   private String location;
   @CreationTimestamp
   @Column(updatable = false) // Prevents updating this value later
   private LocalDateTime registeredAt;
   @Override
   public String toString() {
	return "Customer [id=" + id + ", name=" + name + ", gender=" + gender + ", email=" + email + ", username="
			+ username + ", password=" + password + ", contact=" + contact + ", location=" + location
			+ ", registeredAt=" + registeredAt + "]";
   }
}