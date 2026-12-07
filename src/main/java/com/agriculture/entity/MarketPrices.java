package com.agriculture.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "market_prices")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MarketPrices {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer marketPriceId;

    @Column(nullable = false)
    private String marketName;

    private String location;

    private BigDecimal minPrice;

    private BigDecimal maxPrice;

    private BigDecimal modalPrice;

    private String unit;

    private LocalDate priceDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Categories category;

}