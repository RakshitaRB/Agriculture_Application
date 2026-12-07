package com.agriculture.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agriculture.entity.Addresses;

public interface AddressesRepository extends JpaRepository<Addresses, Integer> {

}
