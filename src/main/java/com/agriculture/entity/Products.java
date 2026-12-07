
package com.agriculture.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.agriculture.enums.ProductStatus;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Products {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer productId;

    @Column(nullable = false)
    private String productName;

    @Column(columnDefinition = "TEXT")
    private String description;

    private BigDecimal price;

    private BigDecimal availableQuantity;

    private String unit;

    private LocalDate harvestDate;

    private String location;

    @Enumerated(EnumType.STRING)
    private ProductStatus productStatus;

    // Many Products belong to One Category
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Categories category;

    // Many Products belong to One Seller
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seller_id", nullable = false)
    private User seller;

    // One Product has Many CartItems
    @OneToMany(mappedBy = "product")
    private List<CartItems> cartItems;

    // One Product has Many OrderItems
    @OneToMany(mappedBy = "product")
    private List<OrderItems> orderItems;

    // One Product has Many Reviews
    @OneToMany(mappedBy = "product")
    private List<Review> reviews;
}
