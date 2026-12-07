package com.agriculture.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agriculture.entity.FarmerProfile;

public interface FarmerProfileRepository extends JpaRepository<
FarmerProfile, Integer> {

}
