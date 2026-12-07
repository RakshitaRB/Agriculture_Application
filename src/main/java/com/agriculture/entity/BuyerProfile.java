package com.agriculture.entity;

import java.util.List;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "buyer_profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BuyerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer buyerId;

    private String businessName;

    private String buyerType;

    private String businessAddress;

    // One BuyerProfile belongs to one User
    @OneToOne
    @JoinColumn(name = "user_id", unique = true, nullable = false)
    private User user;

    // One BuyerProfile has one Cart
    @OneToOne(mappedBy = "buyer")
    private Carts cart;

    // One BuyerProfile can place multiple Orders
    @OneToMany(mappedBy = "buyer")
    private List<Orders> orders;

    // One BuyerProfile can write multiple Reviews
    @OneToMany(mappedBy = "buyer")
    private List<Review> reviews;
}