
package com.agriculture.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.agriculture.enums.OrderStatus;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer orderId;

    @Column(unique = true, nullable = false)
    private String orderNumber;

    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus;

    private LocalDateTime orderDate;

    private LocalDateTime updatedAt;

    // Many Orders belong to One Buyer
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "buyer_id", nullable = false)
    private BuyerProfile buyer;

    // One Order has One Shipping Address
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shipping_address_id")
    private Addresses shippingAddress;

    // One Order contains Many OrderItems
    @OneToMany(mappedBy = "order",
               cascade = CascadeType.ALL,
               orphanRemoval = true)
    private List<OrderItems> orderItems;

    // One Order can have Many Payments
    @OneToMany(mappedBy = "order")
    private List<Payments> payments;

    // One Order has at most One Delivery
    @OneToOne(mappedBy = "order")
    private Delivery delivery;

    // One Order can have Many Reviews through OrderItems
    // No direct relationship is required here.
}
