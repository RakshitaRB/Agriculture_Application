package com.agriculture.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agriculture.entity.MarketPrices;

public interface MarketPricesRepository extends JpaRepository<MarketPrices, Integer> {

}
