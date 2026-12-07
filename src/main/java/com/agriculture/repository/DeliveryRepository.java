package com.agriculture.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agriculture.entity.Delivery;

public interface DeliveryRepository extends JpaRepository<Delivery, Integer> {

}
