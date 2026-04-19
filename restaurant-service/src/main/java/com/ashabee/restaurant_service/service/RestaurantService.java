package com.ashabee.restaurant_service.service;

import com.ashabee.restaurant_service.Restaurant;
import com.ashabee.restaurant_service.dto.RestaurantRequest;
import com.ashabee.restaurant_service.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Objects;
import org.springframework.lang.NonNull;

@Service
@RequiredArgsConstructor
public class RestaurantService {

    private final RestaurantRepository repository;

    public Restaurant addRestaurant(RestaurantRequest request) {
        Restaurant restaurant = new Restaurant();
        restaurant.setName(request.getName());
        restaurant.setLocation(request.getLocation());
        restaurant.setCuisine(request.getCuisine());
        restaurant.setRating(request.getRating());
        return repository.save(restaurant);
    }

    public List<Restaurant> getAllRestaurants() {
        return repository.findAll();
    }

    public Restaurant getRestaurantById(@NonNull Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Restaurant not found with id: " + id));
    }

    public Restaurant updateRestaurant(@NonNull Long id, RestaurantRequest request) {
        Restaurant restaurant = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Restaurant not found with id: " + id));

        restaurant.setName(request.getName());
        restaurant.setLocation(request.getLocation());
        restaurant.setCuisine(request.getCuisine());
        restaurant.setRating(request.getRating());

        return repository.save(restaurant);
    }

    public void deleteRestaurant(@NonNull Long id) {
        Restaurant restaurant = Objects.requireNonNull(
                repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Restaurant not found with id: " + id)),
                "restaurant");
        repository.delete(restaurant);
    }
}