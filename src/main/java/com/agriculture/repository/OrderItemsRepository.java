package com.agriculture.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agriculture.entity.OrderItems;

public interface OrderItemsRepository extends JpaRepository<OrderItems, Integer> {

}
