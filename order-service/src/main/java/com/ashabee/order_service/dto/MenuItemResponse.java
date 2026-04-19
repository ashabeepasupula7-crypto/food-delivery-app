package com.ashabee.order_service.dto;

import lombok.Data;

@Data
public class MenuItemResponse {
    private Long id;
    private String name;
    private Double price;
    private String description;
    private Long restaurantId;
}
