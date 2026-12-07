
package com.agriculture.entity;

import java.util.List;

import com.agriculture.enums.AddressType;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "addresses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Addresses {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer addressId;

    private String addressLine;

    private String city;

    private String district;

    private String state;

    private String country;

    private String pincode;

    @Enumerated(EnumType.STRING)
    private AddressType addressType;

    private Boolean isDefault;

    // Many Addresses belong to one User
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    

    @OneToMany(mappedBy = "shippingAddress")
    private List<Orders> orders;

    @OneToMany(mappedBy = "deliveryAddress")
    private List<Delivery> deliveries;
}
