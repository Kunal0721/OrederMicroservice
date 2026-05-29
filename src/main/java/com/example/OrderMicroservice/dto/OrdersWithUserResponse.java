package com.example.OrderMicroservice.dto;

import lombok.Data;

@Data
public class OrdersWithUserResponse {
	
	private Long id;
	private String orderName;
	private User user;
}
