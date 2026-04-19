package com.ashabee.restaurant_service.controller;

import com.ashabee.restaurant_service.Menu;
import com.ashabee.restaurant_service.dto.MenuRequest;
import com.ashabee.restaurant_service.service.MenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.lang.NonNull;

@RestController
@RequestMapping("/api/menu")
@RequiredArgsConstructor
public class MenuController {

    private final MenuService service;

    // ✅ CREATE
    @PostMapping
    public Menu add(@RequestBody MenuRequest request) {
        return service.addItem(request);
    }

    // ✅ READ
    @GetMapping("/{restaurantId}")
    public List<Menu> getMenu(@PathVariable Long restaurantId) {
        return service.getMenuByRestaurant(restaurantId);
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable @NonNull Long id) {
        service.deleteItem(id);
        return "Item deleted!";
    }

    // ✅ UPDATE (THIS WAS MISSING ❗)
    @PutMapping("/{id}")
    public Menu update(@PathVariable @NonNull Long id, @RequestBody MenuRequest request) {
        return service.updateItem(id, request);
    }
}