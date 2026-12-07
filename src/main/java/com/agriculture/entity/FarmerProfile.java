
package com.agriculture.entity;

import java.math.BigDecimal;

import com.agriculture.enums.VerificationStatus;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "farmer_profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FarmerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer farmerId;

    private String farmName;

    private String farmLocation;

    private BigDecimal landArea;

    private String landAreaUnit;

    private String farmingType;

    @Enumerated(EnumType.STRING)
    private VerificationStatus verificationStatus;

    // One FarmerProfile belongs to one User
    @OneToOne
    @JoinColumn(name = "user_id", unique = true, nullable = false)
    private User user;
}
