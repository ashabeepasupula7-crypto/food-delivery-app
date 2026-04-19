package com.ashabee.restaurant_service.controller;

import com.ashabee.restaurant_service.Restaurant;
import com.ashabee.restaurant_service.dto.RestaurantRequest;
import com.ashabee.restaurant_service.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.lang.NonNull;

@RestController
@RequestMapping("/api/restaurants")
@RequiredArgsConstructor
public class RestaurantController {

    private final RestaurantService service;

    @PostMapping
    public Restaurant addRestaurant(@RequestBody RestaurantRequest request) {
        return service.addRestaurant(request);
    }

    @GetMapping
    public List<Restaurant> getAllRestaurants() {
        return service.getAllRestaurants();
    }

    @GetMapping("/{id}")
    public Restaurant getRestaurantById(@PathVariable @NonNull Long id) {
        return service.getRestaurantById(id);
    }

    @PutMapping("/{id}")
    public Restaurant updateRestaurant(@PathVariable @NonNull Long id, @RequestBody RestaurantRequest request) {
        return service.updateRestaurant(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRestaurant(@PathVariable @NonNull Long id) {
        service.deleteRestaurant(id);
        return ResponseEntity.ok("Restaurant deleted successfully");
    }

    @GetMapping("/health")
    public String health() {
        return "Restaurant Service is running!";
    }
}