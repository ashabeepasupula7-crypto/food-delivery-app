package com.ashabee.order_service.service;

import com.ashabee.order_service.Order;
import com.ashabee.order_service.dto.MenuItemResponse;
import com.ashabee.order_service.dto.OrderRequest;
import com.ashabee.order_service.dto.OrderStatusUpdateRequest;
import com.ashabee.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;
import java.util.List;
import org.springframework.lang.NonNull;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final RestTemplate restTemplate;
    private final KafkaProducerService kafkaProducerService; // ✅ added

    @Value("${services.user.base-url}")
    private String userServiceBaseUrl;

    @Value("${services.restaurant.base-url}")
    private String restaurantServiceBaseUrl;

    public Order placeOrder(OrderRequest request) {
        validateOrderRequest(request);

        ensureUserExists(request.getUserId());
        ensureRestaurantExists(request.getRestaurantId());
        MenuItemResponse menuItem = findMenuItem(request.getRestaurantId(), request.getItemName());

        Order order = new Order();
        order.setUserId(request.getUserId());
        order.setRestaurantId(request.getRestaurantId());
        order.setItemName(request.getItemName());
        order.setQuantity(request.getQuantity());
        order.setTotalPrice(menuItem.getPrice() * request.getQuantity());
        order.setStatus(request.getStatus() == null ? "PLACED" : request.getStatus());

        // ✅ Save order
        Order savedOrder = orderRepository.save(order);

        // ✅ Send message to Kafka
        kafkaProducerService.sendMessage("Order Created");

        return savedOrder;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(@NonNull Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found with id: " + id));
    }

    public List<Order> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public List<Order> getOrdersByRestaurantId(Long restaurantId) {
        return orderRepository.findByRestaurantId(restaurantId);
    }

    public Order updateOrderStatus(@NonNull Long id, OrderStatusUpdateRequest request) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found with id: " + id));

        if (request.getStatus() == null || request.getStatus().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Status is required");
        }

        order.setStatus(request.getStatus().trim().toUpperCase());
        return orderRepository.save(order);
    }

    private void validateOrderRequest(OrderRequest request) {
        if (request.getUserId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "userId is required");
        }
        if (request.getRestaurantId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "restaurantId is required");
        }
        if (request.getItemName() == null || request.getItemName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "itemName is required");
        }
        if (request.getQuantity() == null || request.getQuantity() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "quantity must be greater than 0");
        }
    }

    private void ensureUserExists(Long userId) {
        String url = userServiceBaseUrl + "/api/users/" + userId;
        try {
            restTemplate.getForObject(url, Object.class);
        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid userId: " + userId);
        }
    }

    private void ensureRestaurantExists(Long restaurantId) {
        String url = restaurantServiceBaseUrl + "/api/restaurants/" + restaurantId;
        try {
            restTemplate.getForObject(url, Object.class);
        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid restaurantId: " + restaurantId);
        }
    }

    private MenuItemResponse findMenuItem(Long restaurantId, String itemName) {
        String url = restaurantServiceBaseUrl + "/api/menu/" + restaurantId;
        MenuItemResponse[] menuItems = restTemplate.getForObject(url, MenuItemResponse[].class);
        if (menuItems == null || menuItems.length == 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No menu items found for restaurantId: " + restaurantId);
        }

        return Arrays.stream(menuItems)
                .filter(menu -> menu.getName() != null && menu.getName().equalsIgnoreCase(itemName))
                .filter(menu -> menu.getPrice() != null)
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Invalid itemName '" + itemName + "' for restaurantId: " + restaurantId
                ));
    }
}