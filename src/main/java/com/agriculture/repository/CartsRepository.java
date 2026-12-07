package com.agriculture.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agriculture.entity.Carts;

public interface CartsRepository extends JpaRepository<Carts, Integer> {

}
