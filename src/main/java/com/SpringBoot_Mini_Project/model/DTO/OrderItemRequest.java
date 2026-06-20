package com.SpringBoot_Mini_Project.model.DTO;

public record OrderItemRequest(
        int productId,
        int quantity
) {}

