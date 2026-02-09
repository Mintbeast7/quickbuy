package com.quickbuy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.quickbuy.entity.OrderEntity;
import com.quickbuy.request.OrderRequest;
import com.quickbuy.service.IOrderService;

@RestController
@RequestMapping("/quickbuy")
public class OrderController {
	
	@Autowired
	IOrderService iOrderService;

	@PostMapping("/placeorder")
	public ResponseEntity createOrder(@RequestBody OrderRequest orderRequest) {
		iOrderService.createOrder(orderRequest);
		return ResponseEntity.ok("Order created successfully");
	}
	
	@GetMapping("/getOrder/{id}")
	public OrderEntity getOrders(@PathVariable int id) {
		return iOrderService.fetchOrder(id);		
	}
}
