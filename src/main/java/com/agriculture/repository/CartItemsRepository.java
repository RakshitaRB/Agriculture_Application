package com.agriculture.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agriculture.entity.CartItems;

public interface CartItemsRepository extends JpaRepository<CartItems, Integer> {

}
