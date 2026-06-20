package com.SpringBoot_Mini_Project.model.DTO;

import java.math.BigDecimal;

public record OrderItemResponse(
		String productName,
		int quantity,
		BigDecimal totalPrice
		) {

}
