package com.SpringBoot_Mini_Project.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SpringBoot_Mini_Project.model.DTO.OrderRequest;
import com.SpringBoot_Mini_Project.model.DTO.OrderResponse;
import com.SpringBoot_Mini_Project.service.Order_service;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class Order_Controller {
	
	@Autowired
	private Order_service service;
	
	@PostMapping("/orders/place")
	public ResponseEntity<OrderResponse> placeOrder(@RequestBody OrderRequest request){
		OrderResponse response = service.placeOrder(request);
		return new ResponseEntity<>(response,HttpStatus.CREATED);
	}
	
	@GetMapping("/orders")
	public ResponseEntity<List<OrderResponse>> getAllOrders(){
		List<OrderResponse> orders = service.getAllOrders();
		return new ResponseEntity<>(orders,HttpStatus.OK);
	}
}
