package com.SpringBoot_Mini_Project.service;

import java.lang.module.ModuleDescriptor.Builder;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.SpringBoot_Mini_Project.repo.OrderRepo;
import com.SpringBoot_Mini_Project.repo.ProductRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.SpringBoot_Mini_Project.model.Order;
import com.SpringBoot_Mini_Project.model.OrderItem;
import com.SpringBoot_Mini_Project.model.Product;
import com.SpringBoot_Mini_Project.model.DTO.OrderItemRequest;
import com.SpringBoot_Mini_Project.model.DTO.OrderItemResponse;
import com.SpringBoot_Mini_Project.model.DTO.OrderRequest;
import com.SpringBoot_Mini_Project.model.DTO.OrderResponse;

@Service
public class Order_service {

	@Autowired
	private ProductRepo productRepo;
	@Autowired
	private OrderRepo orderRepo;

	public OrderResponse placeOrder(OrderRequest request) {
		
		
		
		// TODO Auto-generated method stub
		Order order = new Order();
		String Order_Id = "ORD" + UUID.randomUUID().toString().substring(0,8).toUpperCase();
		order.setOrder_Id(Order_Id);
		order.setCustomerName(request.customerName());
		order.setEmail(request.email());
		order.setStatus("PLACED");
		order.setOrderDate(LocalDate.now());
		
		List<OrderItem> orderItems = new ArrayList<>();
		for(OrderItemRequest itemReq : request.items()) {
			Product product = productRepo.findById(itemReq.productId()).orElseThrow(() -> new RuntimeException("Product Not Fount"));
			product.setStockQuantity(product.getStockQuantity() - itemReq.quantity());
			productRepo.save(product);
			OrderItem orderItem = OrderItem.builder()
					.quantity(itemReq.quantity())
					.product(product)
					.totalPrice(product.getPrice().multiply(BigDecimal.valueOf(itemReq.quantity())))
					.order(order)
					.build();
			orderItems.add(orderItem);
		}
		
		order.setItems(orderItems);
		Order savedOrder = orderRepo.save(order);
		
		List<OrderItemResponse> itemResposes = new ArrayList<>();
		for(OrderItem item : order.getItems()) {
			OrderItemResponse orderItemResponse = new OrderItemResponse(
					item.getProduct().getName(),
					item.getQuantity(),
					item.getTotalPrice()
					);
			itemResposes.add(orderItemResponse);
		}
		OrderResponse orderResponse = new OrderResponse(
				savedOrder.getOrder_Id(),
				savedOrder.getCustomerName(),
				savedOrder.getEmail(),
				savedOrder.getStatus(),
				savedOrder.getOrderDate(),
				itemResposes
				);
		return orderResponse;
	}

	public List<OrderResponse> getAllOrders() {
		// TODO Auto-generated method stub
		List<Order> data =  orderRepo.findAll();
		
		List<OrderResponse> result = new ArrayList<>();
		for(Order entry : data) {
			List<OrderItemResponse> items = new ArrayList<>();
			for(OrderItem items1 : entry.getItems()) {
				OrderItemResponse itemreponse = new OrderItemResponse(
						items1.getProduct().getName(),
						items1.getQuantity(),
						items1.getTotalPrice()
						);
				items.add(itemreponse);
			}

			OrderResponse odr = new OrderResponse(
					entry.getOrder_Id(),
					entry.getEmail(),
					entry.getCustomerName(),
					entry.getStatus(),
					entry.getOrderDate(),
					items
					);
			result.add(odr);
		}
		return result;
	}
	
}
