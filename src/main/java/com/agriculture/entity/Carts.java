
package com.agriculture.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "carts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Carts {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer cartId;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    // One Cart belongs to One Buyer
    @OneToOne
    @JoinColumn(name = "buyer_id", unique = true, nullable = false)
    private BuyerProfile buyer;

    // One Cart can contain Many CartItems
    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL,
               orphanRemoval = true)
    private List<CartItems> cartItems;
}
