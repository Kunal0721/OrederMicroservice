package com.example.OrderMicroservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.OrderMicroservice.dto.OrdersWithUserResponse;
import com.example.OrderMicroservice.entity.Orders;
import com.example.OrderMicroservice.repository.OrdersRepository;
import com.example.OrderMicroservice.service.OrderService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/orders")
@AllArgsConstructor
public class OrderController {

	@Autowired
	private OrdersRepository repo;
	private OrderService service;
	
	@GetMapping
	public List<Orders> getll() {
		return repo.findAll();
	}

	@GetMapping("/{id}")
	public OrdersWithUserResponse getOne(@PathVariable Long id) {
		return service.getOne(id);
	}

	@PostMapping
	public Orders createOrder(@RequestBody Orders order) {
		return repo.save(order);
	}

	@DeleteMapping("/{id}")
	public String orderDelete(@PathVariable Long id) {
		repo.deleteById(id);
		return "order deleted successfully..";
	}
}
