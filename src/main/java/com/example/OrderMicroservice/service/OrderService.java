package com.example.OrderMicroservice.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.OrderMicroservice.dto.OrdersWithUserResponse;
import com.example.OrderMicroservice.dto.User;
import com.example.OrderMicroservice.entity.Orders;
import com.example.OrderMicroservice.repository.OrdersRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class OrderService {
	
	private OrdersRepository repo;
	private RestTemplate rest;
	
	public OrdersWithUserResponse getOne(Long id) {
		Orders order = repo.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
		
		User user = rest.getForObject("http://localhost:8081/user/" + order.getUserId(), User.class);
		
		OrdersWithUserResponse or = new OrdersWithUserResponse();
		or.setId(order.getId());
		or.setOrderName(order.getOrderName());
		or.setUser(user);
		
		return or;
	}
}
