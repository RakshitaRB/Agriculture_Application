package com.agriculture.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agriculture.entity.Payments;

public interface PaymentsRepository extends JpaRepository<Payments, Integer> {

}
