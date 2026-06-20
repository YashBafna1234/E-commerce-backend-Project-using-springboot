package com.SpringBoot_Mini_Project.model.DTO;

import java.util.List;

public record OrderRequest(
		String customerName,
		String email,
		List<OrderItemRequest> items
		) {

}
