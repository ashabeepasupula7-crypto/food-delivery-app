package com.ashabee.restaurant_service.repository;

import com.ashabee.restaurant_service.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
}