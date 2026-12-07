package com.agriculture.entity;

import java.time.LocalDateTime;

import com.agriculture.enums.DeliveryStatus;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "deliveries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Delivery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer deliveryId;

    @Column(unique = true)
    private String trackingNumber;

    @Enumerated(EnumType.STRING)
    private DeliveryStatus deliveryStatus;

    private LocalDateTime shippedDate;

    private LocalDateTime expectedDeliveryDate;

    private LocalDateTime deliveredDate;

    @OneToOne
    @JoinColumn(name = "order_id", unique = true, nullable = false)
    private Orders order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "delivery_address_id")
    private Addresses deliveryAddress;
}