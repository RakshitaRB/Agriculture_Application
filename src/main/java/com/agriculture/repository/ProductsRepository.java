package com.agriculture.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agriculture.entity.Products;
import com.agriculture.enums.ProductStatus;

public interface ProductsRepository extends JpaRepository<Products, Integer> {
	
	List<Products> findByProductName(String productName);

	List<Products> findByLocation(String location);

	List<Products> findByProductStatus(ProductStatus productStatus);

}
