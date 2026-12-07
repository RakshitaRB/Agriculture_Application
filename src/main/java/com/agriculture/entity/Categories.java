
package com.agriculture.entity;

import java.util.List;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "categories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Categories {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer categoryId;

    @Column(unique = true, nullable = false)
    private String categoryName;

    private String description;

    private Boolean status;

    // One Category can have many Products
    @OneToMany(mappedBy = "category")
    private List<Products> products;
   

    @OneToMany(mappedBy = "category")
    private List<MarketPrices> marketPrices;

    // Add marketPrices relationship when MarketPrice is created
}
