package com.agriculture.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agriculture.entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Integer> {

}
