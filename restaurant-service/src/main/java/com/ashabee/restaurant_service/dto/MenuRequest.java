package com.ashabee.restaurant_service.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;

@Data
public class MenuRequest {

    @JsonAlias("itemName")
    private String name;
    private Double price;
    private String description;
    private Long restaurantId;
}