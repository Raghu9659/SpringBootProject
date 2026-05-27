package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.FoodOrder;

@Service
public class OrderService {
	
	List<FoodOrder> orders = new ArrayList<>();
	
	
	//Add Order
	public String addOrder(FoodOrder order) {
		 
		orders.add(order);
		return "Order Added Successfully";
	}
	
	//Get All Orders
	public List<FoodOrder> getAllOrder(){
		return orders;
	}
	
	//Get Order By ID
	public FoodOrder getOrderById(int id) {
		
		for(FoodOrder order : orders) {
			if (order.getOrderId() == id) {
				return order;
			}
			
			
		}
		return null;
	}
	
	//Update Order
	
	public String updateOrder(int id, FoodOrder updateOrder) {
		
		for(FoodOrder order : orders) {
			
			if(order.getOrderId() == id) {
				order.setCustomerName(updateOrder.getCustomerName());
				order.setFoodItem(updateOrder.getFoodItem());
				order.setQuantity(updateOrder.getQuantity());
				order.setPrice(updateOrder.getPrice());
				
				return "Order Updated Successfully";
			}
		}
		
		return "Order Not Found";
	}
	//Delete Order
	public String deleteOrder(int id) {
		
		for(FoodOrder order : orders) {
			
			if(order.getOrderId() == id) {
				orders.remove(order);
				return "order Deleted Successfully";
			}
		}
		
		return "Order Not Found";
	}
	

}
