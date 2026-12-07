package com.agriculture.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agriculture.entity.Categories;

public interface CategoriesRepository extends JpaRepository<Categories, Integer> {

}
