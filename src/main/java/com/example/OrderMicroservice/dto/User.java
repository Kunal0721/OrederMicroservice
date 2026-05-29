package com.example.OrderMicroservice.dto;

import lombok.Data;

@Data
public class User {
	
	private Long id;
	private String name;
	private String phone;
	private String email;
}
