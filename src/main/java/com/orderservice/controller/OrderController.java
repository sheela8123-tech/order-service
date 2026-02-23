package com.orderservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.orderservice.kafka.service.OrderService;
import com.orderservice.request.OrderRequest;


@RestController
@RequestMapping("/order")
public class OrderController {


	@Autowired
	OrderService orderService;

	@PostMapping("/place")
	public String placeOrder(@RequestBody OrderRequest orderRequest) {
		System.out.println("OrderController.placeOrder()::::::::::::::::::;");
		String response = orderService.createOrder(orderRequest);
		return response;
}
}
