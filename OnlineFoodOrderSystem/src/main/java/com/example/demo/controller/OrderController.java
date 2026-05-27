package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.FoodOrder;
import com.example.demo.service.OrderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/orders")
@Validated
public class OrderController {
	
	@Autowired
	OrderService service;
	
	//GET ALL
	@GetMapping
	public List<FoodOrder> getAllOrders(){
		return service.getAllOrder();
	}
	
	//GET BY ID
	@GetMapping("/{id}")
	public FoodOrder getOrderById(@PathVariable int id) {
		return service.getOrderById(id);
	}
	
	//ADD
	@PostMapping
	public String addOrder(@Valid @RequestBody FoodOrder order) {
		return service.addOrder(order);
	}
	
	//PUT
	@PutMapping("/{id}")
	public String updateOrder(@PathVariable int id, @Valid @RequestBody FoodOrder order) {
		return service.updateOrder(id, order);
	}
	
	//DELETE
	@DeleteMapping("/{id}")
	public String deleteOrder(@PathVariable int id) {
		return service.deleteOrder(id);
	}

}
