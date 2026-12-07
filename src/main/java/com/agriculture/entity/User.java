package com.agriculture.entity;

import java.time.LocalDateTime;
import java.util.List;

import com.agriculture.enums.UserRole;
import com.agriculture.enums.AccountStatus;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer userId;

    @Column(nullable = false, length = 100)
    private String fullName;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(unique = true, length = 15)
    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role;

    @Enumerated(EnumType.STRING)
    private AccountStatus accountStatus;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    // One User has one FarmerProfile
    @OneToOne(mappedBy = "user")
    private FarmerProfile farmerProfile;

    // One User has one BuyerProfile
    @OneToOne(mappedBy = "user")
    private BuyerProfile buyerProfile;

    // One User has multiple Addresses
    @OneToMany(mappedBy = "user")
    private List<Addresses> addresses;

    // One User can list multiple Products
    @OneToMany(mappedBy = "seller")
    private List<Products> products;

    // One User can receive multiple Notifications
    @OneToMany(mappedBy = "user")
    private List<Notification> notifications;
}