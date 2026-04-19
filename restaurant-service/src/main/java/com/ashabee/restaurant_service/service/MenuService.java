package com.ashabee.restaurant_service.service;

import com.ashabee.restaurant_service.Menu;
import com.ashabee.restaurant_service.dto.MenuRequest;
import com.ashabee.restaurant_service.repository.MenuRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import org.springframework.lang.NonNull;

@Service
@RequiredArgsConstructor
public class MenuService {

    private final MenuRepository repository;

    // ✅ CREATE
    public Menu addItem(MenuRequest request) {
        Menu menu = new Menu();
        menu.setName(request.getName());
        menu.setPrice(request.getPrice());
        menu.setDescription(request.getDescription());
        menu.setRestaurantId(request.getRestaurantId());

        return repository.save(menu);
    }

    // ✅ READ
    public List<Menu> getMenuByRestaurant(Long restaurantId) {
        return repository.findByRestaurantId(restaurantId);
    }

    // ✅ DELETE
    public void deleteItem(@NonNull Long id) {
        repository.deleteById(id);
    }

    // ✅ UPDATE (NEW 🔥)
    public Menu updateItem(@NonNull Long id, MenuRequest request) {

        Menu menu = Objects.requireNonNull(
                repository.findById(id).orElseThrow(() -> new RuntimeException("Menu not found")),
                "menu");

        if (request.getName() != null) {
            menu.setName(request.getName());
        }
        if (request.getPrice() != null) {
            menu.setPrice(request.getPrice());
        }
        if (request.getDescription() != null) {
            menu.setDescription(request.getDescription());
        }
        if (request.getRestaurantId() != null) {
            menu.setRestaurantId(request.getRestaurantId());
        }

        return repository.save(menu);
    }
}