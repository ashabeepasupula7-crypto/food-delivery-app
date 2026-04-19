package com.ashabee.order_service.dto;

import lombok.Data;

@Data
public class OrderRequest {
    private Long userId;
    private Long restaurantId;
    private String itemName;
    private Integer quantity;
    private Double totalPrice;
    private String status;
}
