package com.agriculture.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agriculture.entity.Orders;

public interface OrdersRepository extends JpaRepository<Orders, Integer> {

}
