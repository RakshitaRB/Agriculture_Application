package com.agriculture.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agriculture.entity.BuyerProfile;

public interface BuyerProfileRepository extends JpaRepository<BuyerProfile, Integer> {

}
